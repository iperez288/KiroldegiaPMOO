package packinfo;
/**
 * ErreserbaException klasea jasotako makina lehenik erreserbatuta baldin badago altxatuko da.
 * @author Iker Perez Anza
 * @version v1
 */
@SuppressWarnings("serial")
public class ErreserbaException extends Exception{

	public ErreserbaException() {
		super();
	}
	
	public ErreserbaException(String message) {
		super(message);
	}
}
