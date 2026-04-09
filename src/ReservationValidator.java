public class ReservationValidator {

    public void validate(String roomType) throws InvalidBookingException {

        if (!(roomType.equals("Single") ||
                roomType.equals("Double") ||
                roomType.equals("Suite"))) {

            throw new InvalidBookingException("Invalid room type selected.");
        }
    }
}