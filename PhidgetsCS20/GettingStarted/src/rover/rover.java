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
      DigitalOutput redLED0 = new DigitalOutput();
      DigitalOutput redLED1 = new DigitalOutput();
      DigitalOutput greenLED0 = new DigitalOutput();
      DigitalOutput greenLED1 = new DigitalOutput();

      //Address
      leftMotors.setChannel(0);
      rightMotors.setChannel(1);
      vAxis.setChannel(0);
      hAxis.setChannel(1);
      redLED0.setHubPort(2);
      redLED0.setIsHubPortDevice(true);
      redLED1.setHubPort(0);
      redLED1.setIsHubPortDevice(true);
      greenLED0.setHubPort(4);
      greenLED0.setIsHubPortDevice(true);
      greenLED1.setHubPort(1);
      greenLED1.setIsHubPortDevice(true);
      

      //Open
      leftMotors.open(5000);
      rightMotors.open(5000);
      vAxis.open(5000);
      hAxis.open(5000);
      redLED0.open(1000);
      redLED1.open(1000);
      greenLED0.open(1000);
      greenLED1.open(1000);

      //Increase acceleration 
      leftMotors.setAcceleration(leftMotors.getMaxAcceleration());
      rightMotors.setAcceleration(rightMotors.getMaxAcceleration());

      //Use your Phidgets
      while(true){
    	  
    	  
          //Get data from vertical and horizontal axis (values between -1 and 1)
          double verticalAxis = vAxis.getVoltageRatio();
          double horizontalAxis = hAxis.getVoltageRatio();
          if (verticalAxis > 0.2) {
        	  redLED0.setState(true);
        	  redLED1.setState(true);
        	  greenLED0.setState(false);
        	  greenLED1.setState(false);
          } else if (verticalAxis < -0.2) {
        	  greenLED0.setState(true);
        	  greenLED1.setState(true);
        	  redLED0.setState(false);
        	  redLED1.setState(false);
          } else {
        	  greenLED0.setState(false);
        	  greenLED1.setState(false);
        	  redLED0.setState(false);
        	  redLED1.setState(false);
          }
          //System.out.println(verticalAxis);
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
