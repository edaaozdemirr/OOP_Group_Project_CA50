/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package justice;
import main.MainDashboard;
import globalPeace.Donations;
import globalPeace.PeaceBuilderInfoFrame;
import stronginstitutions.InstitutionViewerFrame;
import stronginstitutions.AuditFeedbackForm;
import stronginstitutions.InfrastructurePolicyHub;
import javax.swing.JOptionPane;

//for file manipulation
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;


/**
 *
 * @author edaoz
 */
public class ActionGUI extends javax.swing.JFrame {
    
    // Stores submitted action assessments
    private ArrayList<ActionSuggestion> assessmentList = new ArrayList<>();

    // Save the assessment file to the user's Desktop
    private static final File ACTION_STORAGE_FILE = new File(
        System.getProperty("user.home"),
        "Desktop" + File.separator + "action_assessments.txt"
    );

    // Next form number
    private int nextFormNumber = 1;

    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(ActionGUI.class.getName());


    public ActionGUI() {
        initComponents();
        loadAssessmentsFromFile();
        
        // Immediate Danger checkboxes
        jCheckBox1.addActionListener(e -> {
            if (jCheckBox1.isSelected()) {
                jCheckBox2.setSelected(false);
            } else {
                jCheckBox2.setSelected(true);
            }
        });

        jCheckBox2.addActionListener(e -> {
            if (jCheckBox2.isSelected()) {
                jCheckBox1.setSelected(false);
            } else {
                jCheckBox1.setSelected(true);
            }
        });

        // Communication checkboxes
        jCheckBox3.addActionListener(e -> {
            if (jCheckBox3.isSelected()) {
                jCheckBox4.setSelected(false);
            } else {
                jCheckBox4.setSelected(true);
            }
        });

        jCheckBox4.addActionListener(e -> {
            if (jCheckBox4.isSelected()) {
                jCheckBox3.setSelected(false);
            } else {
                jCheckBox3.setSelected(true);
            }
        });
    }
    
    
    // Load saved assessments into the ArrayList
    private void loadAssessmentsFromFile() {

        File file = ACTION_STORAGE_FILE;

        if (!file.exists()) {
            return;
        }

        assessmentList.clear();
        nextFormNumber = 1;

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {

            String line;

            while ((line = reader.readLine()) != null) {

                if (!line.trim().isEmpty()) {

                    try {
                        ActionSuggestion assessment =
                                ActionSuggestion.fromFileRecord(line);

                        assessmentList.add(assessment);

                        // Find the next available form number
                        if (assessment.getFormNumber() >= nextFormNumber) {
                            nextFormNumber = assessment.getFormNumber() + 1;
                        }

                    } catch (IllegalArgumentException ex) {
                        System.out.println("Skipping invalid assessment record: " + line);
                    }
                }
            }

        } catch (IOException ex) {

            JOptionPane.showMessageDialog(
                    this,
                    "Error loading assessments: " + ex.getMessage(),
                    "File Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    // Save all assessments from the ArrayList into the same text file
    private void saveAssessmentsToFile() {

        try (BufferedWriter writer =
                new BufferedWriter(new FileWriter(ACTION_STORAGE_FILE))) {

            for (ActionSuggestion assessment : assessmentList) {

                writer.write(assessment.toFileRecord());
                writer.newLine();
            }

            JOptionPane.showMessageDialog(
                    this,
                    "Assessments saved successfully!\n"
                    + "Total forms saved: " + assessmentList.size()
                    + "\nFile: " + ACTION_STORAGE_FILE,
                    "Save Successful",
                    JOptionPane.INFORMATION_MESSAGE
            );

        } catch (IOException ex) {

            JOptionPane.showMessageDialog(
                    this,
                    "Error saving assessments: " + ex.getMessage(),
                    "File Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    // Read the text file and display its contents in an organised format
    private void viewAssessmentsFile() {

        File file = ACTION_STORAGE_FILE;

        if (!file.exists()) {
            JOptionPane.showMessageDialog(
                    this,
                    "No assessment file exists yet. Please save your assessments first."
            );
            return;
        }

        StringBuilder content = new StringBuilder();

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {

            String line;

            while ((line = reader.readLine()) != null) {

                if (!line.trim().isEmpty()) {

                    ActionSuggestion assessment =
                            ActionSuggestion.fromFileRecord(line);

                    content.append("====================================\n");
                    content.append("       ACTION ASSESSMENT FORM ")
                            .append(assessment.getFormNumber()).append("\n");
                    content.append("====================================\n\n");

                    content.append(assessment.getSummary());
                    content.append("\n\n");
                }
            }

            if (content.length() == 0) {
                content.append("The assessment file is empty.");
            }

            // Display the records in a scrollable window
            javax.swing.JTextArea textArea =
                    new javax.swing.JTextArea(content.toString(), 20, 45);

            textArea.setEditable(false);
            textArea.setCaretPosition(0);

            javax.swing.JScrollPane scrollPane =
                    new javax.swing.JScrollPane(textArea);

            JOptionPane.showMessageDialog(
                    this,
                    scrollPane,
                    "Saved Action Assessments",
                    JOptionPane.INFORMATION_MESSAGE
            );

        } catch (IOException | IllegalArgumentException ex) {

            JOptionPane.showMessageDialog(
                    this,
                    "Error reading assessment file: " + ex.getMessage(),
                    "File Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    // Clear the contents of the existing file
    private void clearAssessmentsFile() {

        int choice = JOptionPane.showConfirmDialog(
                this,
                "Are you sure you want to permanently clear all saved assessments?",
                "Clear Assessment File",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.WARNING_MESSAGE
        );

        if (choice == JOptionPane.YES_OPTION) {

            try (BufferedWriter writer =
                    new BufferedWriter(new FileWriter(ACTION_STORAGE_FILE))) {

                // An empty writer clears the existing file
                // without deleting or renaming it.

                // Clear the in-memory ArrayList as well
                assessmentList.clear();

                // Start form numbering again
                nextFormNumber = 1;

                JOptionPane.showMessageDialog(
                        this,
                        "The assessment file has been cleared successfully.",
                        "File Cleared",
                        JOptionPane.INFORMATION_MESSAGE
                );

            } catch (IOException ex) {

                JOptionPane.showMessageDialog(
                        this,
                        "Error clearing assessment file: " + ex.getMessage(),
                        "File Error",
                        JOptionPane.ERROR_MESSAGE
                );
            }
        }
    }


    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jMenu1 = new javax.swing.JMenu();
        jScrollPane1 = new javax.swing.JScrollPane();
        jList1 = new javax.swing.JList<>();
        jLabel8 = new javax.swing.JLabel();
        buttonGroup1 = new javax.swing.ButtonGroup();
        buttonGroup2 = new javax.swing.ButtonGroup();
        buttonGroup3 = new javax.swing.ButtonGroup();
        buttonGroup4 = new javax.swing.ButtonGroup();
        jRadioButton1 = new javax.swing.JRadioButton();
        jTextField1 = new javax.swing.JTextField();
        jTextField2 = new javax.swing.JTextField();
        jLabel9 = new javax.swing.JLabel();
        jFormattedTextField1 = new javax.swing.JFormattedTextField();
        jTextField4 = new javax.swing.JTextField();
        jSeparator3 = new javax.swing.JSeparator();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jComboBox1 = new javax.swing.JComboBox<>();
        jLabel3 = new javax.swing.JLabel();
        jComboBox2 = new javax.swing.JComboBox<>();
        jLabel4 = new javax.swing.JLabel();
        jComboBox3 = new javax.swing.JComboBox<>();
        jLabel5 = new javax.swing.JLabel();
        jCheckBox1 = new javax.swing.JCheckBox();
        jCheckBox2 = new javax.swing.JCheckBox();
        jLabel6 = new javax.swing.JLabel();
        jCheckBox3 = new javax.swing.JCheckBox();
        jCheckBox4 = new javax.swing.JCheckBox();
        jLabel7 = new javax.swing.JLabel();
        jComboBox4 = new javax.swing.JComboBox<>();
        jButton1 = new javax.swing.JButton();
        jLabel11 = new javax.swing.JLabel();
        jSeparator1 = new javax.swing.JSeparator();
        jSeparator2 = new javax.swing.JSeparator();
        jTextField5 = new javax.swing.JTextField();
        jTextField6 = new javax.swing.JTextField();
        jButton2 = new javax.swing.JButton();
        jButton3 = new javax.swing.JButton();
        jButton4 = new javax.swing.JButton();
        jButton5 = new javax.swing.JButton();
        MenuBar = new javax.swing.JMenuBar();
        main = new javax.swing.JMenu();
        dashboard = new javax.swing.JMenuItem();
        globalPeace = new javax.swing.JMenu();
        donations = new javax.swing.JMenuItem();
        info = new javax.swing.JMenuItem();
        justice = new javax.swing.JMenu();
        jMenuItem1 = new javax.swing.JMenuItem();
        jMenuItem2 = new javax.swing.JMenuItem();
        strongInstitutions = new javax.swing.JMenu();
        metricViewer = new javax.swing.JMenuItem();
        auditFeedback = new javax.swing.JMenuItem();
        infastructurePolicy = new javax.swing.JMenuItem();

        jMenu1.setText("jMenu1");

        jList1.setModel(new javax.swing.AbstractListModel<String>() {
            String[] strings = { "Item 1", "Item 2", "Item 3", "Item 4", "Item 5" };
            public int getSize() { return strings.length; }
            public String getElementAt(int i) { return strings[i]; }
        });
        jScrollPane1.setViewportView(jList1);

        jLabel8.setText("RESULT:");

        jRadioButton1.setText("jRadioButton1");

        jTextField1.setText("jTextField1");

        jTextField2.setText("jTextField2");

        jLabel9.setText("jLabel9");

        jFormattedTextField1.setText("jFormattedTextField1");
        jFormattedTextField1.addActionListener(this::jFormattedTextField1ActionPerformed);

        jTextField4.setText("jTextField4");

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel1.setText("TAKE ACTION FOR INJUSTICE");

        jLabel2.setText("What type of problem occurred?");

        jComboBox1.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Fight", "Discrimination", "Harrasment", "Human Rights violation", "Bullying", "Something else", "Property dispute", "Noise complaint", "Minor disagreement", "Misunderstanding", "Accidental damage", "Roommate disagreement", " " }));
        jComboBox1.addActionListener(this::jComboBox1ActionPerformed);

        jLabel3.setText("What action did the person take?");

        jComboBox2.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Physical", "Verbal", "None" }));
        jComboBox2.addActionListener(this::jComboBox2ActionPerformed);

        jLabel4.setText("How frequently does the problem happen?");

        jComboBox3.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "One time", "Repeated", "Ongoing" }));

        jLabel5.setText("Is there immediate danger?");

        jCheckBox1.setText("Yes\n");
        jCheckBox1.addActionListener(this::jCheckBox1ActionPerformed);

        jCheckBox2.setSelected(true);
        jCheckBox2.setText("No");

        jLabel6.setText("Is the person willing to communicate?");

        jCheckBox3.setSelected(true);
        jCheckBox3.setText("Yes\n");
        jCheckBox3.addActionListener(this::jCheckBox3ActionPerformed);

        jCheckBox4.setText("No");
        jCheckBox4.addActionListener(this::jCheckBox4ActionPerformed);

        jLabel7.setText("What is the urgency level?");

        jComboBox4.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Low", "Medium", "High" }));

        jButton1.setText("SUBMIT");
        jButton1.addActionListener(this::jButton1ActionPerformed);

        jLabel11.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel11.setText("Resource Links:");

        jTextField5.setText("https://www.flac.ie/");
        jTextField5.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jTextField5MouseClicked(evt);
            }
        });
        jTextField5.addActionListener(this::jTextField5ActionPerformed);

        jTextField6.setText("https://www.crimevictimshelpline.ie/");
        jTextField6.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jTextField6MouseClicked(evt);
            }
        });
        jTextField6.addActionListener(this::jTextField6ActionPerformed);

        jButton2.setText("Home");
        jButton2.addActionListener(this::jButton2ActionPerformed);

        jButton3.setText("Save as file");
        jButton3.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jButton3MouseClicked(evt);
            }
        });
        jButton3.addActionListener(this::jButton3ActionPerformed);

        jButton4.setText("View file");
        jButton4.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jButton4MouseClicked(evt);
            }
        });
        jButton4.addActionListener(this::jButton4ActionPerformed);

        jButton5.setText("Clear file");
        jButton5.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jButton5MouseClicked(evt);
            }
        });
        jButton5.addActionListener(this::jButton5ActionPerformed);

        main.setText("Main");

        dashboard.setText("Main dashboard");
        dashboard.addActionListener(this::dashboardActionPerformed);
        main.add(dashboard);

        MenuBar.add(main);

        globalPeace.setText("Global Peace");

        donations.setText("Donations");
        donations.addActionListener(this::donationsActionPerformed);
        globalPeace.add(donations);

        info.setText("Info");
        info.addActionListener(this::infoActionPerformed);
        globalPeace.add(info);

        MenuBar.add(globalPeace);

        justice.setText("Justice");

        jMenuItem1.setText("Take Action Form");
        jMenuItem1.addActionListener(this::jMenuItem1ActionPerformed);
        justice.add(jMenuItem1);

        jMenuItem2.setText("Explore Cases");
        jMenuItem2.addActionListener(this::jMenuItem2ActionPerformed);
        justice.add(jMenuItem2);

        MenuBar.add(justice);

        strongInstitutions.setText("Strong Institutions");

        metricViewer.setText("Institution Performance & Metric Viewer");
        metricViewer.addActionListener(this::metricViewerActionPerformed);
        strongInstitutions.add(metricViewer);

        auditFeedback.setText("Audit Feedback Form");
        auditFeedback.addActionListener(this::auditFeedbackActionPerformed);
        strongInstitutions.add(auditFeedback);

        infastructurePolicy.setText("Infastructure Policy Hub");
        infastructurePolicy.addActionListener(this::infastructurePolicyActionPerformed);
        strongInstitutions.add(infastructurePolicy);

        MenuBar.add(strongInstitutions);

        setJMenuBar(MenuBar);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jButton3, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jButton4)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jButton5)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jButton2)
                .addGap(21, 21, 21))
            .addGroup(layout.createSequentialGroup()
                .addGap(27, 27, 27)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel4)
                            .addComponent(jLabel5)
                            .addComponent(jLabel6)
                            .addComponent(jLabel7))
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jComboBox3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addGroup(layout.createSequentialGroup()
                                        .addComponent(jCheckBox1, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(jCheckBox2, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)))
                                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                            .addGroup(layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jComboBox4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addGroup(layout.createSequentialGroup()
                                        .addComponent(jCheckBox3, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(jCheckBox4, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)))
                                .addGap(0, 0, Short.MAX_VALUE))))
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jButton1)
                            .addGroup(layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel2)
                                    .addComponent(jLabel3))
                                .addGap(71, 71, 71)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jComboBox2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jComboBox1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))))
                        .addContainerGap())))
            .addGroup(layout.createSequentialGroup()
                .addComponent(jSeparator1)
                .addContainerGap())
            .addGroup(layout.createSequentialGroup()
                .addGap(93, 93, 93)
                .addComponent(jLabel1)
                .addGap(0, 0, Short.MAX_VALUE))
            .addGroup(layout.createSequentialGroup()
                .addGap(43, 43, 43)
                .addComponent(jLabel11)
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jTextField6, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jSeparator2))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jTextField5, javax.swing.GroupLayout.PREFERRED_SIZE, 143, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addContainerGap())))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addComponent(jLabel1)
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2)
                    .addComponent(jComboBox1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel3)
                    .addComponent(jComboBox2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel4)
                    .addComponent(jComboBox3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel5)
                    .addComponent(jCheckBox1)
                    .addComponent(jCheckBox2))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel6)
                    .addComponent(jCheckBox3)
                    .addComponent(jCheckBox4))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel7)
                    .addComponent(jComboBox4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addComponent(jButton1)
                .addGap(15, 15, 15)
                .addComponent(jSeparator1, javax.swing.GroupLayout.PREFERRED_SIZE, 10, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(31, 31, 31)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel11)
                    .addComponent(jTextField5, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(30, 30, 30)
                .addComponent(jSeparator2, javax.swing.GroupLayout.PREFERRED_SIZE, 0, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(62, 62, 62)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jButton2)
                            .addComponent(jButton3)
                            .addComponent(jButton4)
                            .addComponent(jButton5))
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(layout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jTextField6, javax.swing.GroupLayout.PREFERRED_SIZE, 22, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 0, Short.MAX_VALUE))))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jComboBox1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jComboBox1ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jComboBox1ActionPerformed

    private void jComboBox2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jComboBox2ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jComboBox2ActionPerformed

    private void jCheckBox1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jCheckBox1ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jCheckBox1ActionPerformed

    private void jCheckBox3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jCheckBox3ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jCheckBox3ActionPerformed

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
       
        String selectedProblem = jComboBox1.getSelectedItem()
                .toString().toLowerCase().replace(" ", "_");

        if (selectedProblem.equals("harrasment")) {
            selectedProblem = "harassment";
        }

        String selectedPersonAction =
                jComboBox2.getSelectedItem().toString().toLowerCase();

        String selectedFrequency =
                jComboBox3.getSelectedItem().toString();

        String selectedUrgency =
                jComboBox4.getSelectedItem().toString().toLowerCase();

        boolean danger = jCheckBox1.isSelected();
        boolean willingToCommunicate = jCheckBox3.isSelected();

        // Create a new assessment object
        ActionSuggestion assessment = new ActionSuggestion();

        // Assign a unique form number
        assessment.setFormNumber(nextFormNumber);

        // Store the GUI answers
        assessment.setValues(
                selectedProblem,
                selectedPersonAction,
                selectedFrequency,
                danger,
                willingToCommunicate,
                selectedUrgency
        );

        // Calculate the assessment result
        assessment.calculateAssessment();

        // Store the object in the ArrayList
        assessmentList.add(assessment);

        // Prepare the next form number
        nextFormNumber++;

        // Display the result
        JOptionPane.showMessageDialog(
                this,
                "Assessment completed!\n\n"
                + "Form Number: " + assessment.getFormNumber()
                + "\nTotal Score: " + assessment.getTotalScore()
                + "\nDecision: " + assessment.getDecisionResult()
                + "\n\nClick Save as file to store it.",
                "Assessment Result",
                JOptionPane.INFORMATION_MESSAGE
        );
        

    }//GEN-LAST:event_jButton1ActionPerformed

    private void jFormattedTextField1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jFormattedTextField1ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jFormattedTextField1ActionPerformed

    private void jTextField5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jTextField5ActionPerformed

    }//GEN-LAST:event_jTextField5ActionPerformed

    private void jTextField6ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jTextField6ActionPerformed

    }//GEN-LAST:event_jTextField6ActionPerformed

    private void dashboardActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_dashboardActionPerformed
        MainDashboard mainDash = new MainDashboard();
        mainDash.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_dashboardActionPerformed

    private void donationsActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_donationsActionPerformed
        Donations donateForm = new Donations();
        donateForm.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_donationsActionPerformed

    private void infoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_infoActionPerformed
        PeaceBuilderInfoFrame PeaceInfoForm = new PeaceBuilderInfoFrame();
        PeaceInfoForm.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_infoActionPerformed

    private void jMenuItem1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jMenuItem1ActionPerformed
        ActionGUI actionForm = new ActionGUI();
        actionForm.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_jMenuItem1ActionPerformed

    private void jMenuItem2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jMenuItem2ActionPerformed
        CasesGUI casesForm = new CasesGUI();
        casesForm.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_jMenuItem2ActionPerformed

    private void metricViewerActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_metricViewerActionPerformed
        //Creating a new instance of the GUI
        InstitutionViewerFrame viewerFrame = new InstitutionViewerFrame();
        viewerFrame.setVisible(true); //Make the GUI frame visible on the screen
        this.dispose();      //closes the main dashboard
    }//GEN-LAST:event_metricViewerActionPerformed

    private void auditFeedbackActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_auditFeedbackActionPerformed
        AuditFeedbackForm feedbackForm = new AuditFeedbackForm();
        feedbackForm.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_auditFeedbackActionPerformed

    private void infastructurePolicyActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_infastructurePolicyActionPerformed
        InfrastructurePolicyHub policyHub = new InfrastructurePolicyHub();
        policyHub.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_infastructurePolicyActionPerformed

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed
        MainDashboard main = new MainDashboard();
        main.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_jButton2ActionPerformed

    private void jTextField5MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jTextField5MouseClicked
        try {
            java.awt.Desktop.getDesktop().browse(
                new java.net.URI(jTextField5.getText())
            );
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this,"Unable to open the website.");
        }
    }//GEN-LAST:event_jTextField5MouseClicked

    private void jTextField6MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jTextField6MouseClicked
        try {
            java.awt.Desktop.getDesktop().browse(
                new java.net.URI(jTextField6.getText())
            );
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this,
                "Unable to open the website.");
        }
    }//GEN-LAST:event_jTextField6MouseClicked

    private void jCheckBox4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jCheckBox4ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jCheckBox4ActionPerformed
    
    private void jButton3MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jButton3MouseClicked
        // TODO add your handling code here:
    }//GEN-LAST:event_jButton3MouseClicked

    private void jButton4MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jButton4MouseClicked
        // TODO add your handling code here:
    }//GEN-LAST:event_jButton4MouseClicked

    private void jButton5MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jButton5MouseClicked
        // TODO add your handling code here:
    }//GEN-LAST:event_jButton5MouseClicked

    private void jButton3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton3ActionPerformed
        saveAssessmentsToFile();
    }//GEN-LAST:event_jButton3ActionPerformed

    private void jButton4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton4ActionPerformed
        viewAssessmentsFile();
    }//GEN-LAST:event_jButton4ActionPerformed

    private void jButton5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton5ActionPerformed
        clearAssessmentsFile();
    }//GEN-LAST:event_jButton5ActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> new ActionGUI().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JMenuBar MenuBar;
    private javax.swing.JMenuItem auditFeedback;
    private javax.swing.ButtonGroup buttonGroup1;
    private javax.swing.ButtonGroup buttonGroup2;
    private javax.swing.ButtonGroup buttonGroup3;
    private javax.swing.ButtonGroup buttonGroup4;
    private javax.swing.JMenuItem dashboard;
    private javax.swing.JMenuItem donations;
    private javax.swing.JMenu globalPeace;
    private javax.swing.JMenuItem infastructurePolicy;
    private javax.swing.JMenuItem info;
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton2;
    private javax.swing.JButton jButton3;
    private javax.swing.JButton jButton4;
    private javax.swing.JButton jButton5;
    private javax.swing.JCheckBox jCheckBox1;
    private javax.swing.JCheckBox jCheckBox2;
    private javax.swing.JCheckBox jCheckBox3;
    private javax.swing.JCheckBox jCheckBox4;
    private javax.swing.JComboBox<String> jComboBox1;
    private javax.swing.JComboBox<String> jComboBox2;
    private javax.swing.JComboBox<String> jComboBox3;
    private javax.swing.JComboBox<String> jComboBox4;
    private javax.swing.JFormattedTextField jFormattedTextField1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JList<String> jList1;
    private javax.swing.JMenu jMenu1;
    private javax.swing.JMenuItem jMenuItem1;
    private javax.swing.JMenuItem jMenuItem2;
    private javax.swing.JRadioButton jRadioButton1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JSeparator jSeparator1;
    private javax.swing.JSeparator jSeparator2;
    private javax.swing.JSeparator jSeparator3;
    private javax.swing.JTextField jTextField1;
    private javax.swing.JTextField jTextField2;
    private javax.swing.JTextField jTextField4;
    private javax.swing.JTextField jTextField5;
    private javax.swing.JTextField jTextField6;
    private javax.swing.JMenu justice;
    private javax.swing.JMenu main;
    private javax.swing.JMenuItem metricViewer;
    private javax.swing.JMenu strongInstitutions;
    // End of variables declaration//GEN-END:variables
}
