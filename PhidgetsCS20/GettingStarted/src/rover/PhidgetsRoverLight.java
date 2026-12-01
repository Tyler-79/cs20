package rover;


//Add Phidgets Library
import com.phidget22.*;

public class PhidgetsRoverLight {
  public static void main(String[] args) throws Exception{

      //Connect to wireless rover
      Net.addServer("", "192.168.100.1", 5661, "", 0);

      //Create
      LightSensor leftLight = new LightSensor();
      LightSensor rightLight = new LightSensor();
      DCMotor leftMotors = new DCMotor();
      DCMotor rightMotors = new DCMotor();

      //Address
      leftMotors.setChannel(0);
      rightMotors.setChannel(1);
      rightLight.setHubPort(3);
      leftLight.setHubPort(4);

      //Open
      leftLight.open(5000);
      rightLight.open(5000);
      leftMotors.open(5000);
      rightMotors.open(5000);

      //Increase acceleration
      leftMotors.setAcceleration(leftMotors.getMaxAcceleration());
      rightMotors.setAcceleration(rightMotors.getMaxAcceleration());

      //Use your Phidgets
      while (true){

          //Determine which direction to move
          double lightDiff = leftLight.getIlluminance() - rightLight.getIlluminance();
          System.out.println("Light Diff: " + lightDiff);
          
          //If difference is low, do nothing
          if(Math.abs(lightDiff) < 10){
              leftMotors.setTargetVelocity(0);
              leftMotors.setTargetVelocity(0);
          }
          //If there is more light to the left, go left
          else if(lightDiff > 0){
              leftMotors.setTargetVelocity(0.25);
              rightMotors.setTargetVelocity(-0.25);
          }
          //If there is more light to the right, go right
          else{
              leftMotors.setTargetVelocity(-0.25);
              rightMotors.setTargetVelocity(0.25);
          }
          
          //Wait for 250 milliseconds
          Thread.sleep(250);
      }
  }
}
