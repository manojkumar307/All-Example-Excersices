package threads1;

public class Receiver implements Runnable {
	
	private Message message;

	public Receiver(Message message) {
		this.message = message;
	}

	@Override
	public void run() {
		String msg;
		do {
			msg = message.receive();
			System.out.println("Received: " + msg);
			try {
				Thread.sleep(1000);
			} catch (InterruptedException e) {
				Thread.currentThread().interrupt();
			}
		} while (!msg.equals("Bye!"));
	}
}