import javax.swing.JOptionPane;
public class JOptionPaneDemo
{
       public static void main( String[] args )
       {
             String s1 , s2 = "";
             s1 = JOptionPane.showInputDialog("Enter the lenght of S1 (cm):   ");
             s2 = JOptionPane.showInputDialog("Enter the lenght of S2 (cm):   ");
        
             double l1 , l2;

             l1 = Double.parseDouble(s1);
             l2 = Double.parseDouble(s2);

             double areasqcm = l1*l2;
             double areasqm = areasqcm/10000;
             double areasqin = areasqcm/6.452;
             double areasqft = areasqcm/929;

             double hcm = l2;
             double hm = hcm/100;
             double hin = hcm/2.54;
             double hft = hcm/30.48;

             
             String output = "Enter the lenght of S1 (cm): " + s1 + "\n" + "Enter the lenght of S1 (cm): " + s2 + "\n" + "\t\t" + "      Area: " + areasqcm + " sq.cm" + "\n" + "\t\t\t" + "     " + areasqm + " sq.m"+"\n" + "\t\t\t" + "     " +areasqin + " sq.in" + "\n" + "\t\t\t" + "     " +areasqft + " sq.ft" +"\n"+ "\t\t" + "    Height: "+ hcm + " cm" + "\n" + "\t\t\t" + "     " + hm +" m" + "\n" + "\t\t\t" + "     " + hin +" in" + "\n" + "\t\t\t" + "     " + hft + " ft";

             System.out.println(output);
             JOptionPane.showMessageDialog(null, output);



        }
}