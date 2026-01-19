
@ControllerAdvice
public class CustomeException {
	
	
	@ExceptionaHandle(AritmeticaException.class)
	public ResponseEntity<String> handelNullpointException(NullPointException e){
		return new ResponseEntity<>("Null Value Found",HttpStatus.INTERNAL_SERVER_ERROR);
	}

	@ExceptionHandler(Exception.class)
	public ResponseEntity<String> handlerGeneral(Exception r){
		return new ResponseEntity<>("Error :"+e.getMessage(),HttpStatus.INTERNAL_SERVER_ERROR);
	}
}
