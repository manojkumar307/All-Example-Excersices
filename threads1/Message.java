package threads1;

public class Message {
	
	private String content;
	private boolean hasMessage = false;
	
	public synchronized void send (String message) {
		while (hasMessage) {
			try {
				wait();
			} catch (InterruptedException e) {
				Thread.currentThread().interrupt();
			}
		}
		
		content = message;
		hasMessage = true;
		notify();
	}
	
	public synchronized String receive() {
		while (!hasMessage) {
			try {
				wait();
			} catch (InterruptedException e) {
				Thread.currentThread().interrupt();
			}
		}
		
		hasMessage = false;
		notify();
		return content;
	}
}
