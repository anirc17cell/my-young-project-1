import java.util.*;
class Handcricket{
public static void main(String[] args){
Scanner sc=new Scanner(System.in);
Random r=new Random();
int ps=0;int cs=0;//player and computer scores
boolean ot=false;
System.out.println("Welcome to MY handcricket Game:");
System.out.println("Rules: Choose 1 to 6.If your number matches with computer's instincts you're out");
System.out.println("Let's relive our childhood!! Enjoy and its your turn to bat!");
while(!ot){
System.out.println("Enter a number from 1 to 6");
int pc=sc.nextInt();
if(pc<1||pc>6){
System.out.println("Invalid choice ! retype a no between 1 to 6 only");
continue;
}
int cc=r.nextInt(6)+1;
System.out.println("Computer Choose :"+cc);
if(pc==cc){
System.out.println("You re out");
ot=true;
}
else{
ps+=pc;
System.out.println("Your current score="+ ps);
}
}
System.out.println("Computer turn to bat ! Prove your worth");
ot=false;
while(!ot&&cs<=ps){
System.out.println("Enter a number between 1 to 6 :");
int pc=sc.nextInt();
if(pc<1||pc>6){
System.out.println("Invalid choice ! retype a no between 1 to 6 only");
continue;
}
int cc=r.nextInt(6)+1;
System.out.println("Computer Choose :"+cc);
if(pc==cc){
System.out.println("Computer is out");
ot=true;
}
else{
cs+=cc;
System.out.println("Computer current score= "+cs);
}
}
System.out.println("*******Final Score-******");
System.out.println("Your score:="+ps);
System.out.println("Computer score:="+cs);
if(ps>cs){
System.out.println("You proved your heritage");
}else if(cs>ps){
System.out.println("Stupid Bastard ! You lost");
}
else{
System.out.println("You're a certified doomer");
}
}
}