/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package stronginstitutions;
import globalPeace.PeaceBuilderInfoFrame;
import globalPeace.Donations;
import justice.ActionGUI;
import justice.CasesGUI;
import main.MainDashboard;

//full functionality imports
import java.io.BufferedReader; //needed for file reading
import java.io.BufferedWriter; //file writing
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
//JOptionPane pop up for file handling.
import javax.swing.JOptionPane;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;

/**
 *
 * @author Menomi
 */
public class AuditFeedbackForm extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(AuditFeedbackForm.class.getName());
    //keep the objects in memory so theUI can manipulate them
    private final ArrayList<AuditFeedback> feedbackList = new ArrayList<>();
    //used for saving feedback into the file (keep the work persistant)
    private static final String FEEDBACK_STORAGE_FILE = "audit_feedback.txt";
    /**
     * Creates new form AuditFeedbackForm
     */
    public AuditFeedbackForm(){
        initComponents();
        //calls the method to load the existing records
        loadFeedbackFromFile();
    }
    
    // Read current form fields into AuditFeedback object (ArrayList)
    private AuditFeedback readCurrentFormInput(){
        String id = auditTF.getText().trim();
        String name = nameTF.getText().trim();
        String institution = targetInstBox.getSelectedItem() != null
                ? targetInstBox.getSelectedItem().toString().trim() : "";
        String description = issueDisTF.getText().trim();
        String date = dateTF.getText().trim();
        return new AuditFeedback(id, name, institution, description, date);
    }
    //chaeck to see if user has typed anything into the form fields (exclude the date placeholder)
    private boolean hasCurrentInput(AuditFeedback item){
        return !item.getAuditId().isEmpty()
                || !item.getCitizenName().isEmpty()
                || !item.getIssueDescription().isEmpty()
                || (!item.getDateSubmitted().isEmpty() && !item.getDateSubmitted().equals("DD-MM-YYYY")); // need a better way to show format
    }
    // Write full ArrayList to local file 
    //Ensure FILE PERSISTENCE. The method is called when saving and after deleting a record so the file is updated.  
    private void saveFeedbackListToFile(){
        try(BufferedWriter writer = new BufferedWriter(new FileWriter(FEEDBACK_STORAGE_FILE))){
            for(AuditFeedback item : feedbackList){
                writer.write(escapePipe(item.getAuditId()) + "|"
                        + escapePipe(item.getCitizenName()) + "|"
                        + escapePipe(item.getTargetInstitution()) + "|"
                        + escapePipe(item.getIssueDescription()) + "|"
                        + escapePipe(item.getDateSubmitted()));
                writer.newLine();
            }
        }catch(IOException ex){
            JOptionPane.showMessageDialog(
                    this,
                    "Error saving feedback file: " + ex.getMessage(),
                    "File Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }
    // Load previous entries from local file when building
    //reads all of FEEDBACK_STORAGE_FILE to the ArrayList. (Line by line)
    private void loadFeedbackFromFile(){
        feedbackList.clear();
        File file = new File(FEEDBACK_STORAGE_FILE);
        if(!file.exists()){
            return;
        }

        try(BufferedReader reader = new BufferedReader(new FileReader(file))){
            String line;
            while((line = reader.readLine()) != null){
                String[] parts = line.split("\\|", 5);
                if(parts.length == 5){
                    feedbackList.add(new AuditFeedback(parts[0], parts[1], parts[2], parts[3], parts[4]));
                }
            }
        }catch(IOException ex){
            JOptionPane.showMessageDialog(
                    this,
                    "Error loading feedback file: " + ex.getMessage(),
                    "File Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }
    //Delete a record from the ArrayList and rewrite the file
    private void deleteSelectedFeedbackFromFile(){
        if(feedbackList.isEmpty()){
            JOptionPane.showMessageDialog(this, "There are no saved records to delete.");
            return;
        }

        AuditFeedback[] items = feedbackList.toArray(new AuditFeedback[0]);
        //JOptionPane pop up dropdown to select the record to be deleted.
        AuditFeedback selected = (AuditFeedback) JOptionPane.showInputDialog(
                this,
                "Select a feedback entry to delete permanently:",
                "Delete Feedback Record",
                JOptionPane.WARNING_MESSAGE,
                null,
                items,
                items[0]
        );

        if(selected != null){
            feedbackList.remove(selected);
            //rewrite the file so the deleted record is reflected
            saveFeedbackListToFile();
            JOptionPane.showMessageDialog(this, "Deleted record: " + selected.getAuditId());
        }
    }
    // Download all saved inputs + current unsaved form input to a chosen file
    //private void downloadFeedbackIncludingCurrentInput() {
        //JFileChooser chooser = new JFileChooser();
        //chooser.setSelectedFile(new File("audit_feedback_export.txt"));

        //if (chooser.showSaveDialog(this) == JFileChooser.APPROVE_OPTION) {
            //File targetFile = chooser.getSelectedFile();
            //StringBuilder report = new StringBuilder();
            //report.append("=== SAVED AUDIT FEEDBACK ===\n\n");

            //for (AuditFeedback item : feedbackList) {
                //report.append(item.toFormattedBlock());
            //}

            //AuditFeedback current = readCurrentFormInput();
            //if (hasCurrentInput(current)) {
                //report.append("\n=== CURRENT FORM INPUT ===\n\n");
                //report.append(current.toFormattedBlock());
            //}

            //try (BufferedWriter writer = new BufferedWriter(new FileWriter(targetFile))) {
                //writer.write(report.toString());
                //JOptionPane.showMessageDialog(this, "Exported feedback to:\n" + targetFile.getAbsolutePath());
            //}catch (IOException ex) {
                //JOptionPane.showMessageDialog(
                        //this,
                        //"Failed to download file: " + ex.getMessage(),
                        //"Export Error",
                        //JOptionPane.ERROR_MESSAGE
                //);
            //}
        //}
    //}

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        auditLbl = new javax.swing.JLabel();
        auditTF = new javax.swing.JTextField();
        discriptionLbl = new javax.swing.JLabel();
        nameLbl = new javax.swing.JLabel();
        nameTF = new javax.swing.JTextField();
        targetInsLbl = new javax.swing.JLabel();
        issueDisLbl = new javax.swing.JLabel();
        targetInstBox = new javax.swing.JComboBox<>();
        jScrollPane1 = new javax.swing.JScrollPane();
        issueDisTF = new javax.swing.JTextField();
        dateTF = new javax.swing.JTextField();
        saveBtn = new javax.swing.JButton();
        viewBtn = new javax.swing.JButton();
        clearBtn = new javax.swing.JButton();
        titleLbl = new javax.swing.JLabel();
        dateLbl = new javax.swing.JLabel();
        homeBtn = new javax.swing.JButton();
        instBtn = new javax.swing.JButton();
        projectBtn = new javax.swing.JButton();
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

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setPreferredSize(new java.awt.Dimension(1200, 800));

        auditLbl.setText("Audit ID :");

        auditTF.setBackground(new java.awt.Color(204, 255, 204));
        auditTF.setText("1001");
        auditTF.addActionListener(this::auditTFActionPerformed);

        discriptionLbl.setFont(new java.awt.Font("SimSun-ExtB", 0, 18)); // NOI18N
        discriptionLbl.setForeground(new java.awt.Color(0, 102, 0));
        discriptionLbl.setText("Submit and review your thoughts about Policies and accountability of Institutions");

        nameLbl.setText("Citizen Name:");

        nameTF.setBackground(new java.awt.Color(204, 255, 204));
        nameTF.setText("Sarah Joy");
        nameTF.addActionListener(this::nameTFActionPerformed);

        targetInsLbl.setText("Target Institution:");

        issueDisLbl.setText("Issue Discription:");

        targetInstBox.setBackground(new java.awt.Color(204, 255, 204));
        targetInstBox.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Department of Health", "Department of Education", "Dublin City Council", "Item 4" }));
        targetInstBox.addActionListener(this::targetInstBoxActionPerformed);

        issueDisTF.setBackground(new java.awt.Color(204, 255, 204));
        jScrollPane1.setViewportView(issueDisTF);

        dateTF.setBackground(new java.awt.Color(204, 255, 204));
        dateTF.addActionListener(this::dateTFActionPerformed);

        saveBtn.setBackground(new java.awt.Color(0, 191, 120));
        saveBtn.setText("Submit/Save");
        saveBtn.addActionListener(this::saveBtnActionPerformed);

        viewBtn.setBackground(new java.awt.Color(128, 208, 239));
        viewBtn.setText("View/Display");
        viewBtn.addActionListener(this::viewBtnActionPerformed);

        clearBtn.setBackground(new java.awt.Color(66, 77, 224));
        clearBtn.setText("Clear\n");
        clearBtn.addActionListener(this::clearBtnActionPerformed);

        titleLbl.setBackground(new java.awt.Color(0, 51, 153));
        titleLbl.setFont(new java.awt.Font("SimSun-ExtG", 0, 18)); // NOI18N
        titleLbl.setForeground(new java.awt.Color(0, 102, 0));
        titleLbl.setText("Feedback and Your Thoughts");

        dateLbl.setText("Date Submitted: (DD-MM-YYYY )");

        homeBtn.setText("Home");
        homeBtn.addActionListener(this::homeBtnActionPerformed);

        instBtn.setText("Institution viewer");
        instBtn.addActionListener(this::instBtnActionPerformed);

        projectBtn.setText("Project tracker");
        projectBtn.addActionListener(this::projectBtnActionPerformed);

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
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(titleLbl, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(discriptionLbl, javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, layout.createSequentialGroup()
                        .addGap(29, 29, 29)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(nameLbl)
                                    .addComponent(targetInsLbl)
                                    .addComponent(issueDisLbl)
                                    .addComponent(auditLbl)
                                    .addComponent(dateLbl))
                                .addGap(106, 106, 106)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(auditTF)
                                    .addComponent(nameTF)
                                    .addComponent(targetInstBox, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(jScrollPane1)
                                    .addComponent(dateTF)))
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(saveBtn)
                                .addGap(205, 205, 205)
                                .addComponent(viewBtn)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(clearBtn)))))
                .addGap(51, 51, 51))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(instBtn)
                .addGap(60, 60, 60)
                .addComponent(projectBtn)
                .addGap(74, 74, 74)
                .addComponent(homeBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 84, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(21, 21, 21))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(titleLbl, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(discriptionLbl, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(auditLbl)
                    .addComponent(auditTF, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(nameLbl)
                    .addComponent(nameTF, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(targetInsLbl)
                    .addComponent(targetInstBox, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(issueDisLbl)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(dateTF, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(dateLbl))
                .addGap(11, 11, 11)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(saveBtn)
                    .addComponent(viewBtn)
                    .addComponent(clearBtn))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(homeBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(instBtn)
                        .addComponent(projectBtn)))
                .addGap(45, 45, 45))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void auditTFActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_auditTFActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_auditTFActionPerformed

    private void nameTFActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_nameTFActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_nameTFActionPerformed

    private void targetInstBoxActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_targetInstBoxActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_targetInstBoxActionPerformed

    private void dateTFActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_dateTFActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_dateTFActionPerformed

    private void saveBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_saveBtnActionPerformed
        AuditFeedback entry = readCurrentFormInput();
        if(entry.getAuditId().isEmpty() || entry.getCitizenName().isEmpty() || entry.getIssueDescription().isEmpty()){
            JOptionPane.showMessageDialog(
                    this,
                    "Please fill in Audit ID, Citizen Name, and Issue Description before saving.",
                    "Missing Information",
                    JOptionPane.WARNING_MESSAGE
            ); 
            return;
        }

        feedbackList.add(entry);
        saveFeedbackListToFile();
        JOptionPane.showMessageDialog(this, "Audit feedback saved.");
    
    }//GEN-LAST:event_saveBtnActionPerformed

    private void viewBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_viewBtnActionPerformed
        //calls the method when view/display button is pressed ( show all the entries)
        loadFeedbackFromFile();
        
        //to display msg if the ArrayList is empty
        StringBuilder sb = new StringBuilder();
        if(feedbackList.isEmpty()){
            sb.append("No saved audit feedback records yet.\n");
        }else{
            for(AuditFeedback item : feedbackList){
                sb.append(item.toFormattedBlock()); // is not empty the StringBuilder is appended with the information
            }
        }
        
        //JOptionPane pop up
        JTextArea viewArea = new JTextArea(sb.toString(), 16, 52);
        viewArea.setEditable(false);
        viewArea.setLineWrap(true);
        viewArea.setWrapStyleWord(true);

        Object[] options = {"Close", "Delete Entry"};
        int choice = JOptionPane.showOptionDialog(
                this,
                new JScrollPane(viewArea),
                "Saved Audit Feedback (" + feedbackList.size() + " records)",
                JOptionPane.DEFAULT_OPTION,
                JOptionPane.INFORMATION_MESSAGE,
                null,
                options,
                options[0]
        );

        if(choice == 1){
            //calls delete methods if user's choice is 1 (delete button)
            deleteSelectedFeedbackFromFile();
        } //else if (choice == 2) {
            //calls the download method if users choice is 2 (download button)
            //downloadFeedbackIncludingCurrentInput();
        //}
    }//GEN-LAST:event_viewBtnActionPerformed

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

    private void dashboardActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_dashboardActionPerformed
        MainDashboard mainDash = new MainDashboard();
        mainDash.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_dashboardActionPerformed
    
    //Clears the form input fields (adds the date format back)
    private void clearBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_clearBtnActionPerformed
        auditTF.setText("");
        nameTF.setText("");
        if(targetInstBox.getItemCount() > 0){
            targetInstBox.setSelectedIndex(0);
        }
        issueDisTF.setText("");
        dateTF.setText("DD-MM-YYYY");
    }

    private String escapePipe(String text){
        if(text == null) {
            return "";
        }
        return text.replace("\r\n", " ").replace("\n", " ").replace("|", "/");
    
    }//GEN-LAST:event_clearBtnActionPerformed

    private void homeBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_homeBtnActionPerformed
        MainDashboard mainDash = new MainDashboard();
        mainDash.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_homeBtnActionPerformed

    private void instBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_instBtnActionPerformed
        InstitutionViewerFrame viewerFrame = new InstitutionViewerFrame();
        viewerFrame.setVisible(true); //Make the GUI frame visible on the screen
        this.dispose(); 
    }//GEN-LAST:event_instBtnActionPerformed

    private void projectBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_projectBtnActionPerformed
        InfrastructurePolicyHub policyHub = new InfrastructurePolicyHub();
        policyHub.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_projectBtnActionPerformed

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
        java.awt.EventQueue.invokeLater(() -> new AuditFeedbackForm().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JMenuBar MenuBar;
    private javax.swing.JMenuItem auditFeedback;
    private javax.swing.JLabel auditLbl;
    private javax.swing.JTextField auditTF;
    private javax.swing.JButton clearBtn;
    private javax.swing.JMenuItem dashboard;
    private javax.swing.JLabel dateLbl;
    private javax.swing.JTextField dateTF;
    private javax.swing.JLabel discriptionLbl;
    private javax.swing.JMenuItem donations;
    private javax.swing.JMenu globalPeace;
    private javax.swing.JButton homeBtn;
    private javax.swing.JMenuItem infastructurePolicy;
    private javax.swing.JMenuItem info;
    private javax.swing.JButton instBtn;
    private javax.swing.JLabel issueDisLbl;
    private javax.swing.JTextField issueDisTF;
    private javax.swing.JMenuItem jMenuItem1;
    private javax.swing.JMenuItem jMenuItem2;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JMenu justice;
    private javax.swing.JMenu main;
    private javax.swing.JMenuItem metricViewer;
    private javax.swing.JLabel nameLbl;
    private javax.swing.JTextField nameTF;
    private javax.swing.JButton projectBtn;
    private javax.swing.JButton saveBtn;
    private javax.swing.JMenu strongInstitutions;
    private javax.swing.JLabel targetInsLbl;
    private javax.swing.JComboBox<String> targetInstBox;
    private javax.swing.JLabel titleLbl;
    private javax.swing.JButton viewBtn;
    // End of variables declaration//GEN-END:variables
}
