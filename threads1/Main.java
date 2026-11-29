package threads1;

public class Main {

	public static void main(String[] args) {
		Message sharedMessage = new Message();

		Thread senderThread = new Thread(new Sender(sharedMessage), "Sender-Thread");
		Thread receiverThread = new Thread(new Receiver(sharedMessage), "Receiver-Thread");

		senderThread.start();
		receiverThread.start();
	}
}