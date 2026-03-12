import java.util.*;

class UseCase6RoomAllocationService {

  // Queue to store booking requests (FIFO)
  private static Queue<String> bookingQueue = new LinkedList<>();

  // Map to store room type -> allocated room IDs
  private static Map<String, Set<String>> allocatedRooms = new HashMap<>();

  // Inventory for room types
  private static Map<String, Integer> inventory = new HashMap<>();

  public static void main(String[] args) {

    // Initialize inventory
    inventory.put("Single", 2);
    inventory.put("Double", 2);
    inventory.put("Suite", 1);

    // Initialize room allocation sets
    allocatedRooms.put("Single", new HashSet<>());
    allocatedRooms.put("Double", new HashSet<>());
    allocatedRooms.put("Suite", new HashSet<>());

    // Add booking requests to queue
    bookingQueue.add("Single");
    bookingQueue.add("Double");
    bookingQueue.add("Suite");
    bookingQueue.add("Single");
    bookingQueue.add("Double");

    System.out.println("Processing Booking Requests...\n");

    // Process queue
    while (!bookingQueue.isEmpty()) {
      String roomType = bookingQueue.poll();
      processBooking(roomType);
    }

    // Display final allocation
    System.out.println("\nFinal Room Allocations:");
    for (String type : allocatedRooms.keySet()) {
      System.out.println(type + " -> " + allocatedRooms.get(type));
    }
  }

  // Method to process booking request
  private static void processBooking(String roomType) {

    int available = inventory.getOrDefault(roomType, 0);

    if (available <= 0) {
      System.out.println("No available rooms for type: " + roomType);
      return;
    }

    // Generate unique room ID
    String roomId = generateRoomId(roomType);

    // Ensure uniqueness
    Set<String> roomSet = allocatedRooms.get(roomType);

    if (!roomSet.contains(roomId)) {
      roomSet.add(roomId);

      // Update inventory immediately
      inventory.put(roomType, available - 1);

      System.out.println("Reservation Confirmed -> "
              + "Room Type: " + roomType
              + ", Room ID: " + roomId);
    }
  }

  // Method to generate unique room ID
  private static String generateRoomId(String roomType) {
    return roomType.substring(0, 1).toUpperCase() + UUID.randomUUID().toString().substring(0, 5);
  }
}