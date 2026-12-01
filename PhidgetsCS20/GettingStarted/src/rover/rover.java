package rover;

//Add Phidgets Library
import com.phidget22.*;

public class rover {
  public static void main(String[] args) throws Exception{

      //Connect to wireless rover
      Net.addServer("", "192.168.100.1", 5661, "", 0);

      //Create
      DCMotor leftMotors = new DCMotor();
      DCMotor rightMotors = new DCMotor();
      VoltageRatioInput vAxis = new VoltageRatioInput(); 
      VoltageRatioInput hAxis = new VoltageRatioInput();
      DigitalOutput redLED = new DigitalOutput();
      DigitalOutput greenLED = new DigitalOutput();

      //Address
      leftMotors.setChannel(0);
      rightMotors.setChannel(1);
      vAxis.setChannel(0);
      hAxis.setChannel(1);
      redLED.setHubPort(2);
      redLED.setIsHubPortDevice(true);
      greenLED.setHubPort(4);
      greenLED.setIsHubPortDevice(true);
      

      //Open
      leftMotors.open(5000);
      rightMotors.open(5000);
      vAxis.open(5000);
      hAxis.open(5000);
      redLED.open(1000);
      greenLED.open(1000);

      //Increase acceleration 
      leftMotors.setAcceleration(leftMotors.getMaxAcceleration());
      rightMotors.setAcceleration(rightMotors.getMaxAcceleration());

      //Use your Phidgets
      while(true){
    	  
    	  
          //Get data from vertical and horizontal axis (values between -1 and 1)
          double verticalAxis = vAxis.getVoltageRatio();
          double horizontalAxis = hAxis.getVoltageRatio();
          if (verticalAxis > 0.2) {
        	  redLED.setState(true);
        	  greenLED.setState(false);
          } else if (verticalAxis < -0.2) {
        	  greenLED.setState(true);
        	  redLED.setState(false);
          } else {
        	  greenLED.setState(false);
        	  redLED.setState(false);
          }
          System.out.println(verticalAxis);
          //Use thumbstick data to figure how each side of rover should move
          double leftMotorsSpeed = verticalAxis - horizontalAxis;
          double rightMotorsSpeed = verticalAxis + horizontalAxis;

          //Limit values to between -1 and 1
          if(leftMotorsSpeed > 1) leftMotorsSpeed = 1;
          if(leftMotorsSpeed < -1) leftMotorsSpeed = -1;
          if(rightMotorsSpeed > 1) rightMotorsSpeed = 1;
          if(rightMotorsSpeed < -1) rightMotorsSpeed = -1;

          //Apply values 
          leftMotors.setTargetVelocity(leftMotorsSpeed); 
          rightMotors.setTargetVelocity(rightMotorsSpeed);

          //Wait for 100 milliseconds
          Thread.sleep(100);
      }
  }
}
