//package com.codequest.controller;
//
//import com.codequest.model.User;
//import com.codequest.service.UserService;
//import com.codequest.util.Session;
//import com.codequest.model.Problem;
//import com.codequest.service.LibraryService;
//import com.codequest.service.UserProgressService;
//
//import java.util.Scanner;
//
//public class Main {
//
//    public static void main(String[] args) {
//
//        Scanner sc = new Scanner(System.in);
//
//        UserService userService = new UserService();
//
//        while (true) {
//
//            System.out.println("\n========== CODEQUEST ==========");
//            System.out.println("1. Register");
//            System.out.println("2. Login");
//            System.out.println("3. Exit");
//            System.out.print("Enter Choice : ");
//
//            int choice = Integer.parseInt(sc.nextLine());
//
//            switch (choice) {
//
//                case 1:
//
//                    System.out.print("Username : ");
//                    String username = sc.nextLine();
//
//                    System.out.print("Email : ");
//                    String email = sc.nextLine();
//
//                    System.out.print("Password : ");
//                    String password = sc.nextLine();
//
//                    User user = new User();
//
//                    user.setUsername(username);
//                    user.setEmail(email);
//                    user.setPassword(password);
//
//                    if (userService.register(user)) {
//
//                        System.out.println("\n✅ Registration Successful!");
//
//                    } else {
//
//                        System.out.println("\n❌ Registration Failed!");
//
//                    }
//
//                    break;
//                case 2:
//
//                    System.out.print("Email : ");
//                    String loginEmail = sc.nextLine();
//
//                    System.out.print("Password : ");
//                    String loginPassword = sc.nextLine();
//
//                    User loggedInUser = userService.login(loginEmail, loginPassword);
//
//                    if (loggedInUser != null) {
//
//                        System.out.println("\n✅ Login Successful!");
//                        Session.setCurrentUser(loggedInUser);
//                        showDashboard(sc);
//
//                    } else {
//
//                        System.out.println("\n❌ Invalid Email or Password!");
//
//                    }
//
//                    break;
//
//                case 3:
//
//                    System.out.println("Thank you for using CodeQuest ❤️");
//                    System.exit(0);
//
//
//                default:
//
//                    System.out.println("Invalid Choice!");
//
//            }
//
//        }
//
//    }
//
//    public static void showDashboard(Scanner sc) {
//        LibraryService libraryService = new LibraryService();
//        UserProgressService progressService = new UserProgressService();
//
//
//        while (true) {
//
//            System.out.println();
//            System.out.println("========== CODEQUEST DASHBOARD ==========");
//            System.out.println("Welcome " + Session.getCurrentUser().getUsername());
//            System.out.println();
//            System.out.println("1. Search Problem");
//            System.out.println("2. My Problems");
//            System.out.println("3. Mark Solved");
//            System.out.println("4. Statistics");
//            System.out.println("5. Community");
//            System.out.println("6. Logout");
//            System.out.print("Enter Choice: ");
//
//            int choice = Integer.parseInt(sc.nextLine());
//
//            switch (choice) {
//
//                case 1:
//
//                    System.out.print("Platform: ");
//                    String platform = sc.nextLine();
//
//                    System.out.print("Problem Title: ");
//                    String title = sc.nextLine();
//
//                    Problem problem = libraryService.findProblem(platform, title);
//
//                    if(problem == null){
//
//                        System.out.println("❌ Problem not found in library.");
//                        break;
//                    }
//
//
//                    String status = progressService.checkProblemStatus(
//                            Session.getCurrentUser().getUserId(),
//                            problem.getProblemId());
//
//                    if(status != null){
//
//                        System.out.println("\n⚠ This problem is already in your list.");
//                        System.out.println("Status : " + status);
//
//                    }
//
//                    else{
//
//                        if(progressService.addProblem(
//                                Session.getCurrentUser().getUserId(),
//                                problem.getProblemId())){
//
//                            System.out.println("\n🎉 Problem Added Successfully!");
//
//                        }
//
//                    }
//
//                    break;
//                case 2:
//
//                    UserProgressService service =
//                            new UserProgressService();
//
//                    service.showMyProblems(
//                            Session.getCurrentUser().getUserId());
//
//                    break;
//                case 3:
//
//                    System.out.print("Problem Number : ");
//
//                    String no=sc.nextLine();
//
//                    UserProgressService progress=
//                            new UserProgressService();
//
//                    if(progress.markSolved(
//                            Session.getCurrentUser().getUserId(),
//                            no))
//
//                        System.out.println("🎉 Problem marked solved!");
//
//                    else
//
//                        System.out.println("Problem not found!");
//
//                    break;
//                case 4:
//
//                    UserProgressService stats =
//                            new UserProgressService();
//
//                    stats.showStatistics(
//                            Session.getCurrentUser().getUserId());
//
//                    break;
//
//                case 6:
//
//                    Session.logout();
//                    System.out.println("Logged out successfully!");
//                    return;
//
//                default:
//
//                    System.out.println("Feature coming soon...");
//            }
//        }
//    }
//
//}