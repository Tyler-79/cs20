package rover;

//Add Phidgets Library
import com.phidget22.*;

public class PhidgetsRoverTilt {
  public static void main(String[] args) throws Exception{
      //Connect to wireless rover
      Net.addServer("", "192.168.100.1", 5661, "", 0);

      //Create
      DCMotor leftMotors = new DCMotor();
      DCMotor rightMotors = new DCMotor();
      Accelerometer acceleration = new Accelerometer();

      //Address
      leftMotors.setChannel(0);
      rightMotors.setChannel(1);

      //Open
      leftMotors.open(5000);
      rightMotors.open(5000);
      acceleration.open(1000);

      //Increase acceleration
      leftMotors.setAcceleration(leftMotors.getMaxAcceleration());
      rightMotors.setAcceleration(rightMotors.getMaxAcceleration());

      //Use your Phidgets
      while (true){

          //Get axes information
          double x = acceleration.getAcceleration()[0];
          double y = acceleration.getAcceleration()[1];
          double z = acceleration.getAcceleration()[2];

          //calculate tilt angles
          double roll = Math.round(Math.toDegrees(Math.atan(y/z)));
          double pitch = Math.round(Math.toDegrees(Math.atan(x/z)));
          
          System.out.println("Roll Angle: " + roll + "°");
          System.out.println("Pitch Angle: " + pitch + "°");
          
          //Convert angles into values between -1 and 1
          roll = roll/90.0;
          pitch = pitch/90.0;

          //Turning code
          double leftMotorsSpeed = pitch + roll;
          double rightMotorsSpeed = pitch - roll;

          //Make sure input to the target velocity is between -1 and 1
          if(leftMotorsSpeed > 1) leftMotorsSpeed = 1;
          if(leftMotorsSpeed < -1) leftMotorsSpeed = -1;
          if(rightMotorsSpeed > 1) rightMotorsSpeed = 1;
          if(rightMotorsSpeed < -1) rightMotorsSpeed = -1;

          //Move rover
          leftMotors.setTargetVelocity(leftMotorsSpeed);
          rightMotors.setTargetVelocity(rightMotorsSpeed);

          //Wait for 250 milliseconds
          Thread.sleep(250);
      }
  }
}
