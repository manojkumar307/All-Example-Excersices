package threads1;

public class Sender implements Runnable {
	
	private Message message;
	
	

	public Sender(Message message) {
		this.message = message;
	}

	@Override
	public void run() {
		String[] messages = {
				"Hi there!",
				"How are you?",
				"I'm learning about threads.",
				"It's quite interesting!",
				"Bye!"
		};
		
		for (String msg : messages) {
			message.send(msg);
			try {
				Thread.sleep(500);
			} catch (InterruptedException e) {
				Thread.currentThread().interrupt();
			}
		}
	} 
}
