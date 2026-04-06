import java.io.*;
import java.util.*;
class demo
{
	public void login()
    {	
		while(true)
		{
        	System.out.println("************************** HEALTH CARE MANAGEMENT SYSTEM **************************");
			System.out.println("\n*\t\t\t\t 1.Admin Login                                    *");
			System.out.println("\n*\t\t\t\t 2.Patient Login                                  *");
			System.out.println("\n*\t\t\t\t 3.Doctor Login                                   *");
			System.out.println("\n*\t\t\t\t 4.Patient-SIGN-UP                                *");
			System.out.println("\n*\t\t\t\t 5.Exit                                           *");
        	System.out.println("***********************************************************************************");
			
			System.out.println("Enter Your Choice");
	
			int choice;
			Scanner s = new Scanner(System.in);
			choice = s.nextInt();

		
			switch(choice)
			{
				case 1 : admin_login();
						break;
				   
				case 2 : 
						Scanner sc = new Scanner(System.in);
        
        				System.out.println("Enter Your Username:");
        				String username = sc.nextLine().trim();
        
        				System.out.println("Enter Your Password:");
        				String password = sc.nextLine().trim();
						if(doesUserExist(username,password))
						{
							System.out.println("Access granted..!!");
							patients_login(username);
						}
						else
						{
							System.out.println("Login denied..Go and signup..!!");
						}
						break;
				   
				case 3 : doctors_login();
				 		break;
				   
				case 4 : patient_sign_up();
						break;
			
				case 5 : System.exit(0);
			
				default : System.out.println("!!!!!!INVALID CHOICE!!!!!!!");
						break;
			}
		}	
    }

	public void admin_login()
	{
        Scanner admin_ob = new Scanner(System.in);
        String adm_pass, adm_name;
		System.out.println("ENTER ADMIN NAME : :  ");
		adm_name = admin_ob.nextLine().trim();
		System.out.println("ENTER ADMIN PASSWORD : :  ");
		adm_pass  = admin_ob.nextLine().trim();
		if(!verifyLogin(adm_name,adm_pass))
		{
			System.out.println("Login Denied. Invalid Username or Password \n Please Login again");
			admin_login();
		}
		else
		{
			int adm_choice;
			System.out.println("Access Granted");
			do
			{
				System.out.println("************************** WELCOME TO ADMIN PORTAL *********************************");
				System.out.println("\n*\t\t\t\t 1.Doctors List                                    *");
				System.out.println("\n*\t\t\t\t 2.Patients List                                   *");
				System.out.println("\n*\t\t\t\t 3.Add Doctor                                      *");
				System.out.println("\n*\t\t\t\t 4.Remove Doctor                                   *");
				System.out.println("\n*\t\t\t\t 5.Appointments Detail                             *");
				System.out.println("\n*\t\t\t\t 6.LOGOUT                                          *");
				System.out.println("\n*\t\t\t\t 7.Back                                            *");
        		System.out.println("************************************************************************************");
				System.out.println("ENTER CHOICE FOR ADMIN : :  ");

				adm_choice = admin_ob.nextInt();

				switch(adm_choice)
				{
					case 1 : doctor_list();
        					break;
   
					case 2 : patient_list();
            				break;
   
					case 3 : add_doctor();
            				break;
   
					case 4 : remove_doctor();
            				break;
           
            		case 5 : appointment_detail();
            				break;

					case 6 : System.exit(0);

					case 7 : login();
							break;

					default : System.out.println("!!!!!!INVALID CHOICE!!!!!!!");
    						break;
				}
			}
			while(adm_choice != 8);
		}
	}
	
	public static boolean verifyLogin(String username, String password) 
    {
        Boolean result = false;
        BufferedReader reader=null;
        try 
        {
            
            reader = new BufferedReader(new FileReader("Admins_Details.txt"));
            String line;
            while ((line = reader.readLine()) != null) 
            {
                String[] parts = line.split(":");
                if (parts[1].equals(username) && parts[3].equals(password)) 
                {
                    result = true;
                    break;
                }
            }
        } 
        catch (Exception e) 
        {
            System.out.println(e);
        } 
		return result;
    }

	public void doctor_list()
	{
		try (BufferedReader br = new BufferedReader(new FileReader("Doctors_Lists.txt")))
		{
            String line;

            System.out.println("*********************************************************************\n");

            while ((line = br.readLine()) != null)
			{
                String parts[] = line.split(":");
                for (int i = 0; i < parts.length - 1; i += 2)
				{
                    System.out.println(parts[i] + ":" + parts[i + 1]);
                }
                System.out.println("*********************************************************************\n");
            }
        }
		catch (Exception e) 
        {
            System.out.println(e);
        } 
	}		
		
	public void patient_list()
	{
		try (BufferedReader br = new BufferedReader(new FileReader("patients-login.txt")))
		{
            String line;

            System.out.println("*********************************************************************\n");

            while ((line = br.readLine()) != null)
			{
                String parts[] = line.split(":");
                for (int i = 0; i < parts.length - 1; i += 2)
				{
                    System.out.println(parts[i] + ":" + parts[i + 1]);
                }
                System.out.println("*********************************************************************\n");
            }
        }
		catch (Exception e) 
        {
            System.out.println(e);
        } 
	}

	public String getQualification()
	{
		Scanner scanner = new Scanner(System.in);
        String doc_q = "";
        boolean validInput = false;

        while (validInput == false)
		{
            System.out.println("1. General Physicist");
            System.out.println("2. Eyes Specialist");
            System.out.println("3. Heart Specialist");
            System.out.println("4. Bones Specialist");
            System.out.println("5. Lungs Specialist");
            System.out.println("6. Kidney Specialist");
            System.out.println("7. ENT Specialist");
            System.out.println("ENTER DOCTOR QUALIFICATION (Enter the Number) : :");

            doc_q = scanner.nextLine().trim();

            switch (doc_q) {
                case "1":
                    doc_q = "General Physicist";
                    validInput = true;
                    break;
                case "2":
                    doc_q = "Eyes Specialist";
                    validInput = true;
                    break;
                case "3":
                    doc_q = "Heart Specialist";
                    validInput = true;
                    break;
                case "4":
                    doc_q = "Bones Specialist";
                    validInput = true;
                    break;
                case "5":
                    doc_q = "Lungs Specialist";
                    validInput = true;
                    break;
                case "6":
                    doc_q = "Kidney Specialist";
                    validInput = true;
                    break;
                case "7":
                    doc_q = "ENT Specialist";
                    validInput = true;
                    break;
                default:
                    System.out.println("Invalid Qualification..!!");
                    break;
            }
        }
        return doc_q;
    }

	public void add_doctor()
	{
		Scanner add_doc_ob = new Scanner(System.in);

		System.out.println("ENTER DOCTOR_ID : :");
		String doc_id = add_doc_ob.nextLine().trim();

		System.out.println("ENTER DOCTOR PASSWORD : :");
		String doc_pass = add_doc_ob.nextLine().trim();

		System.out.println("ENTER DOCTOR NAME : :");
		String doc_nme = add_doc_ob.nextLine().trim();

		System.out.println("ENTER DOCTOR ENTRY CHARGE: :");
		String doc_chrg = add_doc_ob.nextLine().trim();

		System.out.println("ENTER DOCTOR EMAIL_ID : :");
		String doc_email = add_doc_ob.nextLine().trim();

		System.out.println("ENTER DOCTOR MOBILE_NO : :");
		String doc_mob = add_doc_ob.nextLine().trim();

		String doc_q = getQualification();
		
		try (BufferedWriter bw = new BufferedWriter(new FileWriter("Doctors_Lists.txt", true)))
		{
			
            bw.write("Doctor_ID:" + doc_id); 
			bw.write(":Password:" + doc_pass);
			bw.write(":Name:" + doc_nme);
			bw.write(":Entry_Charge:" + doc_chrg);
			bw.write(":Email_ID:" + doc_email);
			bw.write(":Mobile_NO:" + doc_mob);
			bw.write(":Qualification:" + doc_q + ":");
            bw.newLine();
			System.out.println("Doctor added successfully..!!");
        }
		catch (Exception e) 
        {
            System.out.println(e);
        } 
	}

	public void remove_doctor()
	{
		boolean flag = false;
        Scanner rem_doc_ob = new Scanner(System.in);
    
	    System.out.println("ENTER DOCTOR ID TO REMOVE:");
        String doc_id = rem_doc_ob.nextLine().trim();
    
	    File tempFile = new File("Doctors_Lists.txt.tmp");
        
        try (BufferedReader reader = new BufferedReader(new FileReader("Doctors_Lists.txt"));
             BufferedWriter writer = new BufferedWriter(new FileWriter(tempFile)))
		{
            
            String line;
            while ((line = reader.readLine()) != null)
			{
                String[] parts = line.split(":");
                if (!parts[1].equals(doc_id))
				{
                    writer.write(line);
                    writer.newLine();
                }
				else
				{
                    flag = true;
                }
            }
            
        	if (flag==true)
			{
                System.out.println("Doctor removed successfully.");
            }
			else
			{
                System.out.println("Doctor ID not found.");
            }
        }
		catch (Exception e) 
        {
            System.out.println(e);
        } 
       
        File originalFile = new File("Doctors_Lists.txt");
        if (originalFile.delete())
		{
            if (!tempFile.renameTo(originalFile))
			{
                System.out.println("Could not rename the temporary file.");
            }
        }
		else
		{
            System.out.println("Could not delete the original file.");
        }
    }

	public void appointment_detail()
	{
		try (BufferedReader br = new BufferedReader(new FileReader("appointment_list.txt")))
		{
            String line;

            System.out.println("*********************************************************************\n");

            while ((line = br.readLine()) != null)
			{
                String parts[] = line.split(":");
                for (int i = 0; i < parts.length - 1; i += 2)
				{
                    System.out.println(parts[i] + ":" + parts[i + 1]);
                }
                System.out.println("*********************************************************************\n");
            }
        }
		catch (Exception e) 
        {
            System.out.println(e);
        } 
	}

	public void patients_login(String username)
	{
		
        int pat_choice;
        do
		{
			System.out.println("************************** WELCOME TO PATIENTS PORTAL ******************************");
			System.out.println("\n*\t\t\t\t 1.View Profile                                    *");
			System.out.println("\n*\t\t\t\t 2.View Doctors                                    *");
			System.out.println("\n*\t\t\t\t 3.Book Appointments                               *");
			System.out.println("\n*\t\t\t\t 4.View Report                                     *");
			System.out.println("\n*\t\t\t\t 5.LOGOUT                                          *");
			System.out.println("\n*\t\t\t\t 6.Back                                            *");
       		System.out.println("************************************************************************************");	

			Scanner patient_ob = new Scanner(System.in);

			System.out.println("ENTER CHOICE FOR PATIENT : :  ");

			pat_choice = patient_ob.nextInt();
		
			switch(pat_choice)
			{
				case 1 : view_profile(username);
						break;
				   
				case 2 : view_doctors();
						break;
				   
				case 3 : book_appointments(username);
						break;
				           
				case 4 : view_report_patient(username);
						break;
				   
				case 5 : System.exit(0);

				case 6 : login();
						break;
			
				default : System.out.println("!!!!!!INVALID CHOICE!!!!!!!");
						break;
			}
		}
		while(pat_choice!=6);
	}
		
	public void view_profile(String pat_name)
	{
		boolean found = false;
    	try (BufferedReader br = new BufferedReader(new FileReader("patients-login.txt"))) 
		{
        	String line;
        	while ((line = br.readLine()) != null) 
			{
           		String[] credentials = line.split(":");
            	if (credentials[1].equals(pat_name)) 
				{
                	System.out.println("Patient Name: " + credentials[1]);
                	System.out.println("Password: " + credentials[3]);
                	System.out.println("Age: " + credentials[5]);
                	System.out.println("Gender: " + credentials[7]);
                	System.out.println("Mobile: " + credentials[9]);
                	found = true;
                	break;
           	 	}
        	}
    	} 
		catch (Exception e) 
        {
            System.out.println(e);
        } 
		if (found==false) 
		{
        	System.out.println("No doctor found with the provided ID.");
    	}
	}
		
	public void view_doctors()
	{
		try (BufferedReader br = new BufferedReader(new FileReader("Doctors_Lists.txt")))
		{
            String line;
            int i = 0;

            System.out.println("*********************************************************************\n");

            while ((line = br.readLine()) != null) 
			{
				String parts[] = line.split(":");
				System.out.println(parts[4] + ":" + parts[5]);
				System.out.println(parts[6] + ":" + parts[7]);
				System.out.println(parts[12] + ":" + parts[13]);
                i++;
                if (i % 1 == 0)
				{
                    System.out.println("*********************************************************************\n");
                }
            }
        }
		catch (Exception e) 
        {
            System.out.println(e);
        } 	
	}

	public int generate_appid()
	{
    	int maxId = 0;

    	try (BufferedReader br = new BufferedReader(new FileReader("appointment_list.txt")))
		{
        	String line;
	        while ((line = br.readLine()) != null)
			{
            	String[] parts = line.split(":");
				int appId = Integer.parseInt(parts[1]);
				if(appId > maxId)
				{
                	maxId = appId;
            	}
        	}
    	}
		catch (Exception e) 
        {
            System.out.println(e);
        } 
		return maxId + 1;
	}


	public void book_appointments(String uname)
	{
		System.out.println("************************** BOOKING APPOINTMENT ***********************************");
		System.out.println("\n*\t\t\t\t 1.General Physicist                              *");
		System.out.println("\n*\t\t\t\t 2.Eyes Specialist                                *");
		System.out.println("\n*\t\t\t\t 3.Heart Specialist                               *");
		System.out.println("\n*\t\t\t\t 4.Bones Specialist                               *");
		System.out.println("\n*\t\t\t\t 5.Lungs Specialist                               *");
		System.out.println("\n*\t\t\t\t 6.Kidney Specialist                              *");
		System.out.println("\n*\t\t\t\t 7.ENT Specialist                                 *");
		System.out.println("\n*\t\t\t\t 8.Back                                           *");
        System.out.println("***********************************************************************************");

		Scanner book_ob = new Scanner(System.in);

		System.out.println("ENTER YOUR CHOICE::");
		int book_choice = book_ob.nextInt(); 

		switch(book_choice)
		{
			case 1 :
         			try(BufferedReader br = new BufferedReader(new FileReader("Doctors_Lists.txt"));
             		BufferedWriter bw = new BufferedWriter(new FileWriter("appointment_list.txt", true)))
					{
						Scanner scanner = new Scanner(System.in);
        				String line;
            			boolean flag = false;
						String doctorName = "";
						String doctorFees = "";
            
            			System.out.println("*********************************************************************");
            			System.out.println("ID\tName\t\t\tEntry Fees");
            			while ((line = br.readLine()) != null)
						{
                			String[] parts = line.split(":");
                            if ("General_Physicists".equals(parts[13]))
							{
                    			System.out.println(parts[1] + "  " + parts[5] + "\t\t" + parts[7]);
                   				flag = true;
								doctorName = parts[5];
								doctorFees = parts[7];
                			}
            			}

            			System.out.println("*********************************************************************");

            			if (flag)
						{
                            System.out.println("Choose your doctor (Enter doctor ID):");
                			String docId = scanner.nextLine().trim();

			                System.out.println("Enter Patient's Name:");
            			    String patName = scanner.nextLine().trim();

                			System.out.println("Enter Patient's Age:");
                			String patAge = scanner.nextLine().trim();

                			System.out.println("Enter Patient's Gender:");
                			String patGender = scanner.nextLine().trim();

                			System.out.println("Enter Patient's Problem:");
                			String patProblem = scanner.nextLine().trim();

                			int app_id = generate_appid();

			                bw.write("Appointment_Id:" + app_id + ":Patients_Name:" + patName + ":Patients_Id:" + app_id + ":Age:" + patAge + ":Patients_Gender:" + patGender + ":Doctor_Name:" + doctorName + ":Doctor_Id:" + docId + ":Doctor_Of:General_Physicist" + ":Doctor's_Fee:" + doctorFees + ":Problem:" + patProblem + ":Appointment_Status:Pending:");
							bw.newLine();
                			System.out.println("Appointment booked successfully!");
            			}
						else
						{
                			System.out.println("No General Physicist found in the list.");
            			}

        			}
					catch (Exception e) 
        			{
            			System.out.println(e);
        			}	 
					break;

			case 2 : 
					try(BufferedReader br = new BufferedReader(new FileReader("Doctors_Lists.txt"));
             		BufferedWriter bw = new BufferedWriter(new FileWriter("appointment_list.txt", true)))
					{
						Scanner scanner = new Scanner(System.in);
        				String line;
            			boolean flag = false;
						String doctorName = "";
						String doctorFees = "";
            
            			System.out.println("*********************************************************************");
            			System.out.println("ID\tName\t\t\tEntry Fees");
            			while ((line = br.readLine()) != null)
						{
                			String[] parts = line.split(":");
                            if ("Eyes_Specialists".equals(parts[13]))
							{
                    			System.out.println(parts[1] + "  " + parts[5] + "\t\t" + parts[7]);
                   				flag = true;
								doctorName = parts[5];
								doctorFees = parts[7];
                			}
            			}

            			System.out.println("*********************************************************************");

            			if (flag)
						{
                            System.out.println("Choose your doctor (Enter doctor ID):");
                			String docId = scanner.nextLine().trim();

			                System.out.println("Enter Patient's Name:");
            			    String patName = scanner.nextLine().trim();

                			System.out.println("Enter Patient's Age:");
                			String patAge = scanner.nextLine().trim();

                			System.out.println("Enter Patient's Gender:");
                			String patGender = scanner.nextLine().trim();

                			System.out.println("Enter Patient's Problem:");
                			String patProblem = scanner.nextLine().trim();

                			int app_id = generate_appid();

			                bw.write("Appointment_Id:" + app_id + ":Patients_Name:" + patName + ":Patients_Id:" + app_id + ":Age:" + patAge + ":Patients_Gender:" + patGender + ":Doctor_Name:" + doctorName + ":Doctor_Id:" + docId + ":Doctor_Of:Eyes_Specialists" + ":Doctor's_Fee:" + doctorFees + ":Problem:" + patProblem + ":Appointment_Status:Panding:");
							bw.newLine();
                			System.out.println("Appointment booked successfully!");
            			}
						else
						{
                			System.out.println("No Eyes Specialists found in the list.");
            			}

        			}
					catch (Exception e) 
        			{
            			System.out.println(e);
        			} 
					break;

			case 3 :
					try(BufferedReader br = new BufferedReader(new FileReader("Doctors_Lists.txt"));
             		BufferedWriter bw = new BufferedWriter(new FileWriter("appointment_list.txt", true)))
					{
						Scanner scanner = new Scanner(System.in);
        				String line;
            			boolean flag = false;
						String doctorName = "";
						String doctorFees = "";
            
            			System.out.println("*********************************************************************");
            			System.out.println("ID\tName\t\t\tEntry Fees");
            			while ((line = br.readLine()) != null)
						{
                			String[] parts = line.split(":");
                            if ("Heart_Specialists".equals(parts[13]))
							{
                    			System.out.println(parts[1] + "  " + parts[5] + "\t\t" + parts[7]);
                   				flag = true;
								doctorName = parts[5];
								doctorFees = parts[7];
                			}
            			}

            			System.out.println("*********************************************************************");

            			if (flag)
						{
                            System.out.println("Choose your doctor (Enter doctor ID):");
                			String docId = scanner.nextLine().trim();

			                System.out.println("Enter Patient's Name:");
            			    String patName = scanner.nextLine().trim();

                			System.out.println("Enter Patient's Age:");
                			String patAge = scanner.nextLine().trim();

                			System.out.println("Enter Patient's Gender:");
                			String patGender = scanner.nextLine().trim();

                			System.out.println("Enter Patient's Problem:");
                			String patProblem = scanner.nextLine().trim();

                			int app_id = generate_appid();

			                bw.write("Appointment_Id:" + app_id + ":Patients_Name:" + patName + ":Patients_Id:" + app_id + ":Age:" + patAge + ":Patients_Gender:" + patGender + ":Doctor_Name:" + doctorName + ":Doctor_Id:" + docId + ":Doctor_Of:Heart_Specialists" + ":Doctor's_Fee:" + doctorFees + ":Problem:" + patProblem + ":Appointment_Status:Pending:");
							bw.newLine();
                			System.out.println("Appointment booked successfully!");
            			}
						else
						{
                			System.out.println("No Heart Specialists found in the list.");
            			}

        			}
					catch (Exception e) 
        			{
            			System.out.println(e);
        			}
					break;

			case 4 : 
					try(BufferedReader br = new BufferedReader(new FileReader("Doctors_Lists.txt"));
             		BufferedWriter bw = new BufferedWriter(new FileWriter("appointment_list.txt", true)))
					{
						Scanner scanner = new Scanner(System.in);
        				String line;
            			boolean flag = false;
						String doctorName = "";
						String doctorFees = "";
            
            			System.out.println("*********************************************************************");
            			System.out.println("ID\tName\t\t\tEntry Fees");
            			while ((line = br.readLine()) != null)
						{
                			String[] parts = line.split(":");
                            if ("Bones_Specialists".equals(parts[13]))
							{
                    			System.out.println(parts[1] + "  " + parts[5] + "\t\t" + parts[7]);
                   				flag = true;
								doctorName = parts[5];
								doctorFees = parts[7];
                			}
            			}

            			System.out.println("*********************************************************************");

            			if (flag)
						{
                            System.out.println("Choose your doctor (Enter doctor ID):");
                			String docId = scanner.nextLine().trim();

			                System.out.println("Enter Patient's Name:");
            			    String patName = scanner.nextLine().trim();

                			System.out.println("Enter Patient's Age:");
                			String patAge = scanner.nextLine().trim();

                			System.out.println("Enter Patient's Gender:");
                			String patGender = scanner.nextLine().trim();

                			System.out.println("Enter Patient's Problem:");
                			String patProblem = scanner.nextLine().trim();

                			int app_id = generate_appid();

			                bw.write("Appointment_Id:" + app_id + ":Patients_Name:" + patName + ":Patients_Id:" + app_id + ":Age:" + patAge + ":Patients_Gender:" + patGender + ":Doctor_Name:" + doctorName + ":Doctor_Id:" + docId + ":Doctor_Of:Bones_Specialists" + ":Doctor's_Fee:" + doctorFees + ":Problem:" + patProblem + ":Appointment_Status:Pending:");
							bw.newLine();
                			System.out.println("Appointment booked successfully!");
            			}
						else
						{
                			System.out.println("No Bones Specialists found in the list.");
            			}

        			}
					catch (Exception e) 
        			{
            			System.out.println(e);
        			}
					break;

			case 5 : 
					try(BufferedReader br = new BufferedReader(new FileReader("Doctors_Lists.txt"));
             		BufferedWriter bw = new BufferedWriter(new FileWriter("appointment_list.txt", true)))
					{
						Scanner scanner = new Scanner(System.in);
        				String line;
            			boolean flag = false;
						String doctorName = "";
						String doctorFees = "";
            
            			System.out.println("*********************************************************************");
            			System.out.println("ID\tName\t\t\tEntry Fees");
            			while ((line = br.readLine()) != null)
						{
                			String[] parts = line.split(":");
                            if ("Lungs_Specialists".equals(parts[13]))
							{
                    			System.out.println(parts[1] + "  " + parts[5] + "\t\t" + parts[7]);
                   				flag = true;
								doctorName = parts[5];
								doctorFees = parts[7];
                			}
            			}

            			System.out.println("*********************************************************************");

            			if (flag)
						{
                            System.out.println("Choose your doctor (Enter doctor ID):");
                			String docId = scanner.nextLine().trim();

			                System.out.println("Enter Patient's Name:");
            			    String patName = scanner.nextLine().trim();

                			System.out.println("Enter Patient's Age:");
                			String patAge = scanner.nextLine().trim();

                			System.out.println("Enter Patient's Gender:");
                			String patGender = scanner.nextLine().trim();

                			System.out.println("Enter Patient's Problem:");
                			String patProblem = scanner.nextLine().trim();

                			int app_id = generate_appid();

			                bw.write("Appointment_Id:" + app_id + ":Patients_Name:" + patName + ":Patients_Id:" + app_id + ":Age:" + patAge + ":Patients_Gender:" + patGender + ":Doctor_Name:" + doctorName + ":Doctor_Id:" + docId + ":Doctor_Of:Lungs_Specialists" + ":Doctor's_Fee:" + doctorFees + ":Problem:" + patProblem + ":Appointment_Status:Pending:");
							bw.newLine();
                			System.out.println("Appointment booked successfully!");
            			}
						else
						{
                			System.out.println("No Lungs Specialists found in the list.");
            			}

        			}
					catch (Exception e) 
        			{
            			System.out.println(e);
        			}
					break;

			case 6 : 
					try(BufferedReader br = new BufferedReader(new FileReader("Doctors_Lists.txt"));
             		BufferedWriter bw = new BufferedWriter(new FileWriter("appointment_list.txt", true)))
					{
						Scanner scanner = new Scanner(System.in);
        				String line;
            			boolean flag = false;
						String doctorName = "";
						String doctorFees = "";
            
            			System.out.println("*********************************************************************");
            			System.out.println("ID\tName\t\t\tEntry Fees");
            			while ((line = br.readLine()) != null)
						{
                			String[] parts = line.split(":");
                            if ("Kidney_Specialists".equals(parts[13]))
							{
                    			System.out.println(parts[1] + "  " + parts[5] + "\t\t" + parts[7]);
                   				flag = true;
								doctorName = parts[5];
								doctorFees = parts[7];
                			}
            			}

            			System.out.println("*********************************************************************");

            			if (flag)
						{
                            System.out.println("Choose your doctor (Enter doctor ID):");
                			String docId = scanner.nextLine().trim();

			                System.out.println("Enter Patient's Name:");
            			    String patName = scanner.nextLine().trim();

                			System.out.println("Enter Patient's Age:");
                			String patAge = scanner.nextLine().trim();

                			System.out.println("Enter Patient's Gender:");
                			String patGender = scanner.nextLine().trim();

                			System.out.println("Enter Patient's Problem:");
                			String patProblem = scanner.nextLine().trim();

                			int app_id = generate_appid();

			                bw.write("Appointment_Id:" + app_id + ":Patients_Name:" + patName + ":Patients_Id:" + app_id + ":Age:" + patAge + ":Patients_Gender:" + patGender + ":Doctor_Name:" + doctorName + ":Doctor_Id:" + docId + ":Doctor_Of:Kidney_Specialists" + ":Doctor's_Fee:" + doctorFees + ":Problem:" + patProblem + ":Appointment_Status:Pending:");
							bw.newLine();
                			System.out.println("Appointment booked successfully!");
            			}
						else
						{
                			System.out.println("No Kidney Specialists found in the list.");
            			}

        			}
					catch (Exception e) 
        			{
            			System.out.println(e);
        			}
					break;

			case 7 :
					try(BufferedReader br = new BufferedReader(new FileReader("Doctors_Lists.txt"));
             		BufferedWriter bw = new BufferedWriter(new FileWriter("appointment_list.txt", true)))
					{
						Scanner scanner = new Scanner(System.in);
        				String line;
            			boolean flag = false;
						String doctorName = "";
						String doctorFees = "";
            
            			System.out.println("*********************************************************************");
            			System.out.println("ID\tName\t\t\tEntry Fees");
            			while ((line = br.readLine()) != null)
						{
                			String[] parts = line.split(":");
                            if ("ENT_Specialists".equals(parts[13]))
							{
                    			System.out.println(parts[1] + "  " + parts[5] + "\t\t" + parts[7]);
                   				flag = true;
								doctorName = parts[5];
								doctorFees = parts[7];
                			}
            			}

            			System.out.println("*********************************************************************");

            			if (flag)
						{
                            System.out.println("Choose your doctor (Enter doctor ID):");
                			String docId = scanner.nextLine().trim();

			                System.out.println("Enter Patient's Name:");
            			    String patName = scanner.nextLine().trim();

                			System.out.println("Enter Patient's Age:");
                			String patAge = scanner.nextLine().trim();

                			System.out.println("Enter Patient's Gender:");
                			String patGender = scanner.nextLine().trim();

                			System.out.println("Enter Patient's Problem:");
                			String patProblem = scanner.nextLine().trim();

                			int app_id = generate_appid();

			                bw.write("Appointment_Id:" + app_id + ":Patients_Name:" + patName + ":Patients_Id:" + app_id + ":Age:" + patAge + ":Patients_Gender:" + patGender + ":Doctor_Name:" + doctorName + ":Doctor_Id:" + docId + ":Doctor_Of:ENT_Specialists" + ":Doctor's_Fee:" + doctorFees + ":Problem:" + patProblem + ":Appointment_Status:Pending:");
							bw.newLine();
                			System.out.println("Appointment booked successfully!");
            			}
						else
						{
                			System.out.println("No ENT_Specialists found in the list.");
            			}

        			}
					catch (Exception e) 
        			{
            			System.out.println(e);
        			}
					break;

			case 8 : patients_login(uname); 
					break;

			default : System.out.println("!!!!!!!INVALID CHOICE!!!!!!!");
					break;
		}
	}

	public void view_report_patient(String patientName)
	{
    	boolean found = false;

    	try (BufferedReader patientReader = new BufferedReader(new FileReader("patients-login.txt"));
    	BufferedReader appointmentReader = new BufferedReader(new FileReader("appointment_list.txt")))
		{
		    String line;
 
        	while ((line = patientReader.readLine()) != null)
			{
            	String[] patientDetails = line.split(":");
            	if (patientDetails[1].equalsIgnoreCase(patientName))
				{
                	System.out.println("\nPatient Report:");
                	System.out.println("User's Name: " + patientDetails[1]);
                	System.out.println("Age: " + patientDetails[5]);
					System.out.println("Gender: " + patientDetails[7]);
                	System.out.println("Mobile: " + patientDetails[9]);
                	found = true;
                	break;
            	}
        	}
			if (found)
			{
            	while ((line = appointmentReader.readLine()) != null)
				{
                	String[] appointmentDetails = line.split(":");
                	if (appointmentDetails[3].equalsIgnoreCase(patientName))
					{
                    	System.out.println("Appointment ID: " + appointmentDetails[1]);
                    	System.out.println("Doctor Name: " + appointmentDetails[11]);
                    	System.out.println("Doctor ID: " + appointmentDetails[13]);
                    	System.out.println("Doctor Fees: " + appointmentDetails[17]);
						System.out.println("Disease: " + appointmentDetails[19]);
						System.out.println("Appointment Status: " + appointmentDetails[21]);
						break;
                	}
            	}
        	}
			else
			{
            	System.out.println("No patient found with the provided name or ID.");
        	}
    	} 
		catch (Exception e) 
        {
    		System.out.println(e);
		}
	}

	public boolean doesDoctorExist(String username,String password)
	{
        try (BufferedReader br = new BufferedReader(new FileReader("Doctors_Lists.txt"))) 
		{
            String line;
            while ((line = br.readLine()) != null) 
			{
                String[] credentials = line.split(":");
                if (credentials[1].equals(username) && credentials[3].equals(password)) 
				{
                    return true;
                }
            }
        } 
		catch (Exception e) 
		{
            System.out.println(e);
        }
        return false;
    }

	public void doctors_login()
	{
		int doc_choice;
		Scanner doc_ob = new Scanner(System.in);		
		String doc_pass;
		String doctor_id;
		System.out.println("ENTER DOCTOR_ID : :  ");
		doctor_id = doc_ob.nextLine();
		System.out.println("ENTER DOCTOR PASSWORD : :  ");
		doc_pass  = doc_ob.nextLine();
		try (BufferedReader br = new BufferedReader(new FileReader("Doctors_Lists.txt"))) 
		{
            if (doesDoctorExist(doctor_id,doc_pass)) 
			{
				System.out.println("Access granted..!!");
                do
				{
					System.out.println("************************** WELCOME TO DOCTORS PORTAL *******************************");
					System.out.println("\n*\t\t\t\t 1.View Doctors Profile                            *");
					System.out.println("\n*\t\t\t\t 2.View Appointments                               *");
					System.out.println("\n*\t\t\t\t 3.LOGOUT                                          *");						System.out.println("\n*\t\t\t\t 4.Back                                            *");
        			System.out.println("************************************************************************************");

					System.out.println("ENTER CHOICE FOR DOCTOR : :  ");
		
					doc_choice = doc_ob.nextInt();
		
					switch(doc_choice)
					{
						case 1 : view_doctor_profile(doctor_id);
								 break;
				   
						case 2 : view_doctor_appointments(doctor_id);
			    				 break;
				   
						case 3 : System.exit(0);

						case 4 : login();
								 break;
			
						default : System.out.println("!!!!!!INVALID CHOICE!!!!!!!");
								  break;	
					}
				}
				while(doc_choice!=5);
            }
			else
			{
				System.out.println("Invalid Username or Password..!!\n Please Login Again");
			}
        } 
		catch (Exception e) 
        {
        	System.out.println(e);
        }
	}

	public void view_doctor_profile(String doc_id) 
	{
    	boolean found = false;
    	try (BufferedReader br = new BufferedReader(new FileReader("Doctors_Lists.txt"))) 
		{
        	String line;
        	while ((line = br.readLine()) != null) 
			{
           		String[] credentials = line.split(":");
            	if (credentials.length == 14 && credentials[1].equals(doc_id)) 
				{
                	System.out.println("Doctor ID: " + credentials[1]);
                	System.out.println("Doctor Name: " + credentials[5]);
                	System.out.println("Password: " + credentials[3]);
                	System.out.println("Phone Number: " + credentials[11]);
                	System.out.println("Email: " + credentials[9]);
                	System.out.println("Specialization: " + credentials[13]);
                	found = true;
                	break;
           	 	}
        	}
    	} 
		catch (Exception e) 
        {
        	System.out.println(e);
        }
    	if (!found) 
		{
        	System.out.println("No doctor found with the provided ID.");
    	}
	}

	public void view_doctor_appointments(String doctor_id)
	{
		try (BufferedReader br = new BufferedReader(new FileReader("appointment_list.txt")))
		{
            String line;
            int i = 0;
			boolean  flag = false;
            System.out.println("*********************************************************************\n");

            while ((line = br.readLine()) != null) 
			{
				String parts[] = line.split(":");
				
				if(parts[13].equals(doctor_id) && parts[21].equals("Pending"))
				{
                	System.out.println(parts[0] + ":" + parts[1]);
					System.out.println(parts[2] + ":" + parts[3]);
					System.out.println(parts[4] + ":" + parts[5]);
					System.out.println(parts[6] + ":" + parts[7]);
					System.out.println(parts[8] + ":" + parts[9]);
					System.out.println(parts[18] + ":" + parts[19]);
					System.out.println(parts[20] + ":" + parts[21]);
                	i++;
					flag=true;
                	if (i % 1 == 0)
					{
                    	System.out.println("*********************************************************************\n");
                	}
					
				}
				
            }
			if(flag==false)
			{
					System.out.println("No Appointments Remaining..!!");
			}
        }
		catch (Exception e) 
        {
  			System.out.println(e);
		}	
	}
	
    public void patient_sign_up()
	{
        Scanner sc = new Scanner(System.in);
        
        System.out.println("Enter Your Username:");
        String username = sc.nextLine().trim();
        
        System.out.println("Enter Your Password:");
        String password = sc.nextLine().trim();
        
        if(doesUserExist(username,password))
		{
            System.out.println("Username already exists. Go and login!");
        }
		else
		{
            Scanner patient_ob = new Scanner(System.in);
			System.out.println("ENTER PATIENT AGE : :  ");
			String pat_age = patient_ob.nextLine().trim();
			System.out.println("ENTER PATIENT GENDER : :");
			String pat_gender = patient_ob.nextLine().trim();
			System.out.println("ENTER PATIENT MOBILE NO : :  ");
			String pat_mob = patient_ob.nextLine().trim();	

			try (BufferedWriter bw = new BufferedWriter(new FileWriter("patients-login.txt", true)))
			{
                bw.write("Username:" + username + ":Password:" + password +
				 ":Age:" + pat_age + ":Gender:" + pat_gender + ":Mobile:" + pat_mob + ":");
                bw.newLine();
                System.out.println("Sign-up successful! You can now log in.");
            }
			catch(Exception e)
			{
                System.out.println(e);
            }
        }
    }

    public boolean doesUserExist(String username,String password)
	{
        try (BufferedReader br = new BufferedReader(new FileReader("patients-login.txt"))) 
		{
            String line;
            while ((line = br.readLine()) != null) 
			{
                String[] credentials = line.split(":");
                if (credentials[1].equals(username) && credentials[3].equals(password)) 
				{
                    return true;
                }
            }
        } 
		catch (Exception e) 
		{
            System.out.println(e);
        }
        return false;
    }
}

public class project 
{
    public static void main(String[] args) 
    {
    	demo d = new demo();
		d.login();
    }
}