package utils;

import java.io.*;

public class FileManager {

    private static final String PATIENT_FILE = "src/data/patients.txt";
    private static final String BILL_FILE = "src/data/bills.txt";
    


    public static void savePatient(String patientId,
                                   String name,
                                   String age,
                                   String phone) {

        try {

            File file = new File(PATIENT_FILE);

            if (!file.exists()) {
                file.createNewFile();
            }

            FileWriter writer = new FileWriter(file, true);

            writer.write(patientId + "," +
                    name + "," +
                    age + "," +
                    phone +
                    System.lineSeparator());

            writer.close();

        } catch (IOException e) {
            e.printStackTrace();
        }
    }



    public static boolean patientExists(String patientId) {

        try {

            File file = new File(PATIENT_FILE);

            if (!file.exists()) {
                return false;
            }

            BufferedReader reader =
                    new BufferedReader(new FileReader(file));

            String line;

            while ((line = reader.readLine()) != null) {

                String data[] = line.split(",");

                if (data.length > 0 &&
                        data[0].equals(patientId)) {

                    reader.close();
                    return true;
                }
            }

            reader.close();

        } catch(Exception e) {

            e.printStackTrace();

        }

        return false;
    }




    public static String getPatientDetails(String patientId) {

        try {

            File file = new File(PATIENT_FILE);

            BufferedReader reader =
                    new BufferedReader(new FileReader(file));

            String line;


            while ((line = reader.readLine()) != null) {

                String data[] = line.split(",");


                if(data.length >= 4 &&
                        data[0].equals(patientId)) {


                    reader.close();

                    return "Patient ID : " + data[0]
                            + "\nName : " + data[1]
                            + "\nAge : " + data[2]
                            + "\nPhone : " + data[3];

                }

            }


            reader.close();


        } catch(Exception e){

            e.printStackTrace();

        }


        return "Patient not found.";
    }





    public static String getBillDetails(String patientId) {


        StringBuilder bill = new StringBuilder();


        try {


            File file = new File(BILL_FILE);


            if(!file.exists()) {

                return "No bills found.";

            }


            BufferedReader reader =
                    new BufferedReader(new FileReader(file));


            String line;



            while((line = reader.readLine()) != null) {


                String data[] = line.split(",");



                if(data.length >= 5 &&
                        data[0].equals(patientId)) {


                    bill.append("Patient ID : ")
                            .append(data[0])
                            .append("\n");


                    bill.append("Consultation Fee : ")
                            .append(data[1])
                            .append("\n");


                    bill.append("Medicine Fee : ")
                            .append(data[2])
                            .append("\n");


                    bill.append("Test Fee : ")
                            .append(data[3])
                            .append("\n");


                    bill.append("Total Amount : ")
                            .append(data[4])
                            .append("\n\n");

                }

            }


            reader.close();



        } catch(Exception e) {


            return "Error loading bill details.";

        }



        if(bill.length()==0) {

            return "No bill found for this patient.";

        }


        return bill.toString();

    }

}