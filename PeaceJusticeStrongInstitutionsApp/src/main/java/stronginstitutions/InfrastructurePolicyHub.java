/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */

//Navigation menu imports
package stronginstitutions;
import globalPeace.Donations;
import globalPeace.PeaceBuilderInfoFrame;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import justice.ActionGUI;
import justice.CasesGUI;
import main.MainDashboard;

//Imports for the functionality
import java.util.ArrayList;
import javax.swing.JOptionPane;
import javax.swing.ButtonGroup;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JComboBox;
import javax.swing.JTextField;

//More suitable for online database connection. SO the data is updated for everyone. 

/**
 *
 * @author Menomi
 */
public class InfrastructurePolicyHub extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(InfrastructurePolicyHub.class.getName());
    
    //keep the objects in memory so theUI can manipulate them
    private final ArrayList<PolicyConsult> masterPolicies = new ArrayList<>();
    //private final ArrayList<PolicyConsult> displayedPolicies = new ArrayList<>();
    private final ArrayList<ConsultSubmission> submissions = new ArrayList<>();
    
    private final ArrayList<InfaProject> masterProjects = new ArrayList<>();
    private final ArrayList<InfaProject> searchedProjects = new ArrayList<>();
    //Local file storage for projects
    private static final String PROJECTS_STORAGE_FILE = "new_projects.txt";
    /**
     * Creates new form InfrastructurePolicyHub
     */
    public InfrastructurePolicyHub() {
        initComponents();
        loadInitialPolicies();
        syncPolicies();
        
        //projects section methods 
        loadProjectsFromFile();
        //a button group so only one radio button can be selected
        policyRadionBtn.add(allStatus);
        policyRadionBtn.add(completed);
        policyRadionBtn.add(onGoing);
        policyRadionBtn.add(planning);
        policyRadionBtn.add(onHold);
        allStatus.setSelected(true);
        
    }
    // --- POLICY CONSULTATION SECTION -- //
    
    //Pre loaded policies of the section
    private void loadInitialPolicies(){
        masterPolicies.clear();
        
        masterPolicies.add(new PolicyConsult(
            "Policy-01",
            "Public Procurement Transparency Regulations (S.I. No. 284/2016)",
            "Requires Irish public bodies to advertise tenders and publish contract awards openly to ensure fair competition and accountability.",
            "https://www.gov.ie/en/office-of-government-procurement/collections/procurement-legislation/"
        ));
        masterPolicies.add(new PolicyConsult(
            "Policy-02",
            "Open Data & Re-Use of Public Sector Information Directive (S.I. No. 376/2021)",
            "Mandates that public sector bodies publish non-personal government datasets in open, reusable formats for public transparency.",
            "https://www.gov.ie/en/department-of-public-expenditure-infrastructure-public-service-reform-and-digitalisation/policy-information/open-data-in-ireland/"
        ));
        masterPolicies.add(new PolicyConsult(
            "Policy-03",
            "National Public Procurement Policy Framework & Circular 10/14",
            "Requires public buyers to publish contract award details over €25,000 on eTenders and promotes SME access to public contracts.",
            "https://data.gov.ie/organization/office-of-government-procurement"
        ));
        
    }
    
    //adds the policy data into the GUI cards
    private void syncPolicies(){
        if (masterPolicies.size() > 0){
            //sets each info into the corresponding placeholder in the GUI cards
            policyTitle1.setText(masterPolicies.get(0).getTitle()); //the Title in fetched using the class get method and the info
            policyCard1.setVisible(true);
        }else{
            policyCard1.setVisible(false);
        }
        
        //card 2
        if (masterPolicies.size() > 1){
            policyTitle2.setText(masterPolicies.get(1).getTitle());
            policyCard2.setVisible(true);
        }else{
            policyCard2.setVisible(false);
        }
        
        //card 3
        if (masterPolicies.size() > 2){
            policyTitle3.setText(masterPolicies.get(2).getTitle());
            policyCard3.setVisible(true);
        }else{
            policyCard3.setVisible(false);
        }
        
        consultationPanel.revalidate();
        consultationPanel.repaint();
    }
    
    //The JOptionPane pop up form for the participate now button
    
    private void participationPopup(PolicyConsult selectedPolicy){
        JTextArea summaryArea = new JTextArea(selectedPolicy.getSummary(), 3, 35);
        summaryArea.setEditable(false);
        summaryArea.setLineWrap(true);
        summaryArea.setWrapStyleWord(true);
        
        JTextArea linksArea = new JTextArea(selectedPolicy.getReferenceLinks(), 2, 35);
        linksArea.setEditable(false);
        linksArea.setLineWrap(true);
        linksArea.setWrapStyleWord(true);
        
        JRadioButton supportBtn = new JRadioButton("Support", true);
        JRadioButton neutralBtn = new JRadioButton("Neutral");
        JRadioButton opposeBtn = new JRadioButton("Oppose");
        
        ButtonGroup voteGroup = new ButtonGroup();
        voteGroup.add(supportBtn);
        voteGroup.add(neutralBtn);
        voteGroup.add(opposeBtn);
        
        JPanel votePanel = new JPanel();
        votePanel.add(supportBtn);
        votePanel.add(neutralBtn);
        votePanel.add(opposeBtn);
        
        JTextArea commentArea = new JTextArea(3, 35);
        commentArea.setLineWrap(true);
        commentArea.setWrapStyleWord(true);
        
        Object[] fields = {
            "Policy: " + selectedPolicy.getTitle(),
            "Summary: ",
            new JScrollPane(summaryArea),
            "Additional Information: ",
            new JScrollPane(linksArea),
            "Your Vote: ",
            votePanel,
            "Comments / Opinions: ",
            new JScrollPane(commentArea)
        };
        
        int choice = JOptionPane.showConfirmDialog(
                this, 
                fields,
                "Participate in Consulatation",
                JOptionPane.OK_CANCEL_OPTION,
                JOptionPane.PLAIN_MESSAGE
        );
        
        if(choice == JOptionPane.OK_OPTION){
            String vote = supportBtn.isSelected() ? "Support"
                    :opposeBtn.isSelected() ? "Oppose" : "Neutral";
            String comment = commentArea.getText().trim();
            
            submissions.add(new ConsultSubmission(selectedPolicy.getTitle(), vote, comment));
            JOptionPane.showMessageDialog(
                    this,
                    //final msg to disaply how many stored in the arrylist
                    "Submission recorded (" + vote + "). Total Sumissions: " + submissions.size()
            
            );
        }

    }
    
    // --- END OF POLICY CONSULTATION SECTION -- //
    
    // -- THE PROJECT TRACKER SECTION -- //
    
    private void loadInitialProjects(){
        masterProjects.clear();
        searchedProjects.clear();
            
        //all the master data displayed when filters are not added
        masterProjects.add(new InfaProject(
            "M7 Highway Widening",
            "On going",
            "Kildare",
            "Expanding dual carriageway lanes and upgrading commuter interchanges.",
            "Roads",
            "Transport",
            45000000.0            
        ));
        masterProjects.add(new InfaProject(
            "Liffey Pedestrian & Cycle Bridge",
            "Planning",
            "Dublin",
            "New low-emission river crossing connecting north and south commuter routes.",
            "Bridges",
            "Transport",
            12500000.0            
        ));
        masterProjects.add(new InfaProject(
            "Western Rail Corridor Upgrade",
            "Completed",
            "Galway",
            "Track modernization, signaling automation, and station accessibility upgrades.",
            "Railways",
            "Transport",
            82000000.0            
        ));
        masterProjects.add(new InfaProject(
            "Regional Water Treatment Plant",
            "On Hold",
            "Cork",
            "Upgrading filtration capacity to serve 120,000 additional households.",
            "Water",
            "Utilities",
            28000000.0            
        ));
        searchedProjects.addAll(masterProjects);
        syncProjectCards();
    }
    //method to sync the data into the GUI cards
    private void syncProjectCards(){
        //select the inout details
        if (searchedProjects.size() > 0){
            InfaProject p = searchedProjects.get(0);
            progressLbl.setText(p.getStatus()); //get the marker for the progress bar and set the value entered
            TitleLbl.setText(p.getTitle()); //same as above does it for all the data about projects that needs to be displayed.  
            locationLbl.setText(p.getLocation());
            descriptionArea.setText(p.getDescription());
            project1.setVisible(true);
        }else{
            project1.setVisible(false);
        }
        if(searchedProjects.size() > 1){
            InfaProject p = searchedProjects.get(1);
            progressLbl1.setText(p.getStatus());
            TitleLbl1.setText(p.getTitle());
            locationLbl1.setText(p.getLocation());
            descriptionArea1.setText(p.getDescription());
            project2.setVisible(true);
        }else{
            project2.setVisible(false);
        }
        if(searchedProjects.size() > 2){
            InfaProject p = searchedProjects.get(2);
            progressLbl2.setText(p.getStatus());
            TitleLbl2.setText(p.getTitle());
            locationLbl2.setText(p.getLocation());
            descriptionArea2.setText(p.getDescription());
            project3.setVisible(true);
        }else{
            project3.setVisible(false);
        }
        if(searchedProjects.size() > 3){
            InfaProject p = searchedProjects.get(3);
            progressLbl3.setText(p.getStatus());
            TitleLbl3.setText(p.getTitle());
            locationLbl3.setText(p.getLocation());
            descriptionArea3.setText(p.getDescription());
            project4.setVisible(true);
        }else{
            project4.setVisible(false);
        }
        //only display 4 cards at a time. Rest displayed thru filtering
        
        panelProjectList.revalidate();
        panelProjectList.repaint();
        
    }
    //method for filtering projects
    //similar to filtering in the table (metric viewer)
    private void filtering(){
        searchedProjects.clear();
        
         
        String selectedType = "All Types";
        if(projectDropdown.getSelectedItem() != null){
            selectedType = projectDropdown.getSelectedItem().toString().trim();
        } //The filtering doesn't work for types need to check that
        
        String selectedSector = "All Sectors";
        if(sectorsDropdown.getSelectedItem() != null){
            selectedSector = sectorsDropdown.getSelectedItem().toString().trim();
        }
        
        String selectedStatus = "All Status";
        if(completed.isSelected()){
            selectedStatus = "Completed";
        }else if(onGoing.isSelected()){
            selectedStatus = "On going";
        }else if(planning.isSelected()){
            selectedStatus = "Planning";
        }else if(onHold.isSelected()){
            selectedStatus = "On Hold";
        }
    
    
        
        String selectedLocation = "All Locations";
        if (locationBox.getSelectedItem() != null){
            selectedLocation = locationBox.getSelectedItem().toString().trim();
        } 
        String selectedBudget = "All Budgets";
        if (budgetBox.getSelectedItem() != null){
            selectedBudget = budgetBox.getSelectedItem().toString().trim();
        }
                
        //Add the matching filtered items into displayedEntities Array!!!
        for (InfaProject project : masterProjects){
                      
            boolean matchesType = selectedType.isEmpty() || selectedType.equals("All Types") || project.getType().equalsIgnoreCase(selectedType);
            
            boolean matchesSector = selectedSector.isEmpty() || selectedSector.equals("All Sectors") || project.getSector().equalsIgnoreCase(selectedSector);
            
            boolean matchesLocation = selectedLocation.isEmpty() || selectedLocation.equals("All Locations") || project.getLocation().equalsIgnoreCase(selectedLocation);
            
            double budget = project.getBudget();
            boolean matchesBudget = selectedBudget.isEmpty()
            || selectedBudget.equals("All Budgets")
            || (selectedBudget.equals("Under €20M") && budget < 20000000.0)
            || (selectedBudget.equals("€20M - €50M") && budget >= 20000000.0 && budget <= 50000000.0)
            || (selectedBudget.equals("Over €50M") && budget > 50000000.0);
            boolean matchesStatus = selectedStatus.isEmpty() || selectedStatus.equals("All Status") || project.getStatus().equalsIgnoreCase(selectedStatus);
            
            
            if(matchesType && matchesSector && matchesLocation && matchesBudget &&  matchesStatus){
                searchedProjects.add(project);
            }
        }
        syncProjectCards();
    }
    private String escapePipe(String text){
        if(text == null) {
            return "";
        }
        return text.replace("\r\n", " ").replace("\r", " ").replace("\n", " ").replace("|", "/");
    
    }
    //saving the projects + the newly added projects to a local file. 
    private void saveProjectToFile(){
        try(BufferedWriter writer = new BufferedWriter(new FileWriter(PROJECTS_STORAGE_FILE))){
            for(InfaProject item : masterProjects){
                writer.write(escapePipe(item.getTitle()) + "|"
                        + escapePipe(item.getStatus()) + "|"
                        + escapePipe(item.getLocation()) + "|"
                        + escapePipe(item.getDescription()) + "|"
                        + escapePipe(item.getType()) + "|"
                        + escapePipe(item.getSector()) + "|"
                        + escapePipe(String.valueOf(item.getBudget())));
                writer.newLine();
            }
        }catch(IOException ex){
            JOptionPane.showMessageDialog(
                    this,
                    "Error saving new project to file: " + ex.getMessage(),
                    "File Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }
    //loading the projects from the file into the display cards
    private void loadProjectsFromFile(){
        // Always Display the hardcoded projects
        loadInitialProjects();
        
        File file = new File(PROJECTS_STORAGE_FILE);
        if(!file.exists()){
            return;
        }

        try(BufferedReader reader = new BufferedReader(new FileReader(file))){
            String line;
            while((line = reader.readLine()) != null){
                String[] parts = line.split("\\|", 7);
                if(parts.length == 7){ // there are 7 fields of information
                   double budget = 0.0;
                   try {
                        budget = Double.parseDouble(parts[6].trim());
                    } catch (NumberFormatException ignored) {
                    }
                    masterProjects.add(new InfaProject(parts[0], parts[1], parts[2], parts[3], parts[4], parts[5], budget)); //budget is double
                }
            }
        }catch(IOException ex){
            JOptionPane.showMessageDialog(
                    this,
                    //catch error msg 
                    "Error loading Projects file: " + ex.getMessage(),
                    "File Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
        if (masterProjects.isEmpty()) {
            loadInitialProjects();
        } else {
            searchedProjects.clear();
            searchedProjects.addAll(masterProjects);
            syncProjectCards(); //call sync card method to ensure all are formatted
        }
    }
    
    // -- END OF PROJECT TRACKER SECTION  -- //
    
   
    
    

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        policyRadionBtn = new javax.swing.ButtonGroup();
        panelFilters = new javax.swing.JPanel();
        filtersLbl = new javax.swing.JLabel();
        projectLbl = new javax.swing.JLabel();
        projectDropdown = new javax.swing.JComboBox<>();
        sectorsLbl = new javax.swing.JLabel();
        sectorsDropdown = new javax.swing.JComboBox<>();
        statusLbl = new javax.swing.JLabel();
        allStatus = new javax.swing.JCheckBox();
        completed = new javax.swing.JCheckBox();
        onGoing = new javax.swing.JCheckBox();
        planning = new javax.swing.JCheckBox();
        onHold = new javax.swing.JCheckBox();
        filterLocationLbl = new javax.swing.JLabel();
        locationBox = new javax.swing.JComboBox<>();
        filterBudgetLbl = new javax.swing.JLabel();
        budgetBox = new javax.swing.JComboBox<>();
        addBtn = new javax.swing.JButton();
        applyFiltersBtn = new javax.swing.JButton();
        clearBtn = new javax.swing.JButton();
        panelFooter = new javax.swing.JPanel();
        homeBtn = new javax.swing.JButton();
        feedbackBtn = new javax.swing.JButton();
        instBtn = new javax.swing.JButton();
        panelPolicy = new javax.swing.JPanel();
        policyHeader = new javax.swing.JPanel();
        policyLbl = new javax.swing.JLabel();
        deleteBtn = new javax.swing.JButton();
        policyScroll = new javax.swing.JScrollPane();
        consultationPanel = new javax.swing.JPanel();
        policyCard1 = new javax.swing.JPanel();
        openLbl = new javax.swing.JLabel();
        titleLbl = new javax.swing.JLabel();
        policyTitle1 = new javax.swing.JLabel();
        policyParticipateBtn = new javax.swing.JButton();
        policyCard2 = new javax.swing.JPanel();
        openLbl1 = new javax.swing.JLabel();
        titleLbl1 = new javax.swing.JLabel();
        policyTitle2 = new javax.swing.JLabel();
        policyParticipateBtn1 = new javax.swing.JButton();
        policyCard3 = new javax.swing.JPanel();
        openLbl2 = new javax.swing.JLabel();
        titleLbl2 = new javax.swing.JLabel();
        policyTitle3 = new javax.swing.JLabel();
        policyParticipateBtn2 = new javax.swing.JButton();
        panelProjects = new javax.swing.JPanel();
        headerPanel = new javax.swing.JPanel();
        infasLbl = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        panelProjectList = new javax.swing.JPanel();
        project1 = new javax.swing.JPanel();
        imgPlaceHolder = new javax.swing.JPanel();
        progressLbl = new javax.swing.JLabel();
        TitleLbl = new javax.swing.JLabel();
        locationLbl = new javax.swing.JLabel();
        budgetLbl = new javax.swing.JLabel();
        dateLbl = new javax.swing.JLabel();
        jScrollPane3 = new javax.swing.JScrollPane();
        descriptionArea = new javax.swing.JTextArea();
        project2 = new javax.swing.JPanel();
        imgPlaceHolder1 = new javax.swing.JPanel();
        progressLbl1 = new javax.swing.JLabel();
        TitleLbl1 = new javax.swing.JLabel();
        locationLbl1 = new javax.swing.JLabel();
        budgetLbl1 = new javax.swing.JLabel();
        dateLbl1 = new javax.swing.JLabel();
        jScrollPane4 = new javax.swing.JScrollPane();
        descriptionArea1 = new javax.swing.JTextArea();
        project3 = new javax.swing.JPanel();
        imgPlaceHolder2 = new javax.swing.JPanel();
        progressLbl2 = new javax.swing.JLabel();
        TitleLbl2 = new javax.swing.JLabel();
        locationLbl2 = new javax.swing.JLabel();
        budgetLbl2 = new javax.swing.JLabel();
        dateLbl2 = new javax.swing.JLabel();
        jScrollPane5 = new javax.swing.JScrollPane();
        descriptionArea2 = new javax.swing.JTextArea();
        project4 = new javax.swing.JPanel();
        imgPlaceHolder3 = new javax.swing.JPanel();
        progressLbl3 = new javax.swing.JLabel();
        TitleLbl3 = new javax.swing.JLabel();
        locationLbl3 = new javax.swing.JLabel();
        budgetLbl3 = new javax.swing.JLabel();
        dateLbl3 = new javax.swing.JLabel();
        jScrollPane6 = new javax.swing.JScrollPane();
        descriptionArea3 = new javax.swing.JTextArea();
        projectsPagesBtn = new javax.swing.JPanel();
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
        setBackground(new java.awt.Color(204, 204, 204));
        setMinimumSize(new java.awt.Dimension(1200, 800));
        setPreferredSize(new java.awt.Dimension(1200, 800));

        panelFilters.setBackground(new java.awt.Color(204, 204, 204));
        panelFilters.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 1, 1, 1));

        filtersLbl.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        filtersLbl.setText("Filters");

        projectLbl.setText("Project Type");

        projectDropdown.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "All Types", "Roads", "Bridges", "Railways" }));

        sectorsLbl.setText("Sectors");

        sectorsDropdown.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "All Sectors", "Transport", "Utilities", " " }));

        statusLbl.setText("Status");

        allStatus.setText("All Status");

        completed.setText("Completed");

        onGoing.setText("On going");

        planning.setText("Planning");

        onHold.setText("On Hold");

        filterLocationLbl.setText("Location");

        locationBox.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "All Locations", "Kildare", "Dublin", "Galway", "Cork" }));

        filterBudgetLbl.setText("Budget");

        budgetBox.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "All Budgets", "Under €20M", "€20M - €50M", "Over €50M" }));
        budgetBox.addActionListener(this::budgetBoxActionPerformed);

        addBtn.setText("Add Project");
        addBtn.addActionListener(this::addBtnActionPerformed);

        applyFiltersBtn.setText("Apply Filters");
        applyFiltersBtn.addActionListener(this::applyFiltersBtnActionPerformed);

        clearBtn.setText("Clear All");
        clearBtn.addActionListener(this::clearBtnActionPerformed);

        javax.swing.GroupLayout panelFiltersLayout = new javax.swing.GroupLayout(panelFilters);
        panelFilters.setLayout(panelFiltersLayout);
        panelFiltersLayout.setHorizontalGroup(
            panelFiltersLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelFiltersLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(panelFiltersLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(projectDropdown, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(sectorsDropdown, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(allStatus, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(completed, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(onGoing, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(planning, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(onHold, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(projectLbl, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(sectorsLbl, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(filterLocationLbl, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(locationBox, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(filterBudgetLbl, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(budgetBox, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(panelFiltersLayout.createSequentialGroup()
                        .addComponent(addBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 1, Short.MAX_VALUE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(applyFiltersBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 73, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(panelFiltersLayout.createSequentialGroup()
                        .addGroup(panelFiltersLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(statusLbl)
                            .addGroup(panelFiltersLayout.createSequentialGroup()
                                .addComponent(filtersLbl)
                                .addGap(18, 18, 18)
                                .addComponent(clearBtn)))
                        .addGap(0, 12, Short.MAX_VALUE)))
                .addContainerGap())
        );
        panelFiltersLayout.setVerticalGroup(
            panelFiltersLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelFiltersLayout.createSequentialGroup()
                .addGap(27, 27, 27)
                .addGroup(panelFiltersLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(filtersLbl)
                    .addComponent(clearBtn))
                .addGap(18, 18, 18)
                .addComponent(projectLbl)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(projectDropdown, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(sectorsLbl)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(sectorsDropdown, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(statusLbl)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(allStatus)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(completed)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(onGoing)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(planning)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(onHold)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(filterLocationLbl)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(locationBox, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(filterBudgetLbl)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(budgetBox, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(68, 68, 68)
                .addGroup(panelFiltersLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(addBtn)
                    .addComponent(applyFiltersBtn))
                .addContainerGap(478, Short.MAX_VALUE))
        );

        getContentPane().add(panelFilters, java.awt.BorderLayout.LINE_START);

        panelFooter.setBackground(new java.awt.Color(204, 204, 204));
        panelFooter.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 1, 1, 1));

        homeBtn.setText("Home");
        homeBtn.addActionListener(this::homeBtnActionPerformed);

        feedbackBtn.setText("Feedback form");
        feedbackBtn.addActionListener(this::feedbackBtnActionPerformed);

        instBtn.setText("Institution viewer");
        instBtn.addActionListener(this::instBtnActionPerformed);

        javax.swing.GroupLayout panelFooterLayout = new javax.swing.GroupLayout(panelFooter);
        panelFooter.setLayout(panelFooterLayout);
        panelFooterLayout.setHorizontalGroup(
            panelFooterLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelFooterLayout.createSequentialGroup()
                .addContainerGap(809, Short.MAX_VALUE)
                .addComponent(feedbackBtn)
                .addGap(49, 49, 49)
                .addComponent(instBtn)
                .addGap(122, 122, 122)
                .addComponent(homeBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 97, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(111, 111, 111))
        );
        panelFooterLayout.setVerticalGroup(
            panelFooterLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelFooterLayout.createSequentialGroup()
                .addGap(19, 19, 19)
                .addGroup(panelFooterLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(homeBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 39, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(feedbackBtn)
                    .addComponent(instBtn))
                .addContainerGap(42, Short.MAX_VALUE))
        );

        getContentPane().add(panelFooter, java.awt.BorderLayout.PAGE_END);

        panelPolicy.setBackground(new java.awt.Color(204, 204, 204));

        policyHeader.setBackground(new java.awt.Color(204, 204, 204));

        policyLbl.setBackground(new java.awt.Color(153, 255, 153));
        policyLbl.setFont(new java.awt.Font("Segoe UI Light", 1, 18)); // NOI18N
        policyLbl.setText("Policy Consultations");

        deleteBtn.setText("Delete Policy");
        deleteBtn.addActionListener(this::deleteBtnActionPerformed);

        javax.swing.GroupLayout policyHeaderLayout = new javax.swing.GroupLayout(policyHeader);
        policyHeader.setLayout(policyHeaderLayout);
        policyHeaderLayout.setHorizontalGroup(
            policyHeaderLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(policyHeaderLayout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(policyHeaderLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, policyHeaderLayout.createSequentialGroup()
                        .addComponent(deleteBtn)
                        .addGap(57, 57, 57))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, policyHeaderLayout.createSequentialGroup()
                        .addComponent(policyLbl)
                        .addGap(30, 30, 30))))
        );
        policyHeaderLayout.setVerticalGroup(
            policyHeaderLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(policyHeaderLayout.createSequentialGroup()
                .addGap(35, 35, 35)
                .addComponent(policyLbl)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(deleteBtn)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        consultationPanel.setLayout(new javax.swing.BoxLayout(consultationPanel, javax.swing.BoxLayout.Y_AXIS));

        policyCard1.setBackground(new java.awt.Color(0, 153, 51));

        openLbl.setText("Open");

        titleLbl.setText("Close in 18 days");

        policyTitle1.setText("Title");

        policyParticipateBtn.setText("Participate Now");
        policyParticipateBtn.addActionListener(this::policyParticipateBtnActionPerformed);

        javax.swing.GroupLayout policyCard1Layout = new javax.swing.GroupLayout(policyCard1);
        policyCard1.setLayout(policyCard1Layout);
        policyCard1Layout.setHorizontalGroup(
            policyCard1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(policyCard1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(policyCard1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(policyCard1Layout.createSequentialGroup()
                        .addComponent(openLbl)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 93, Short.MAX_VALUE)
                        .addComponent(titleLbl))
                    .addGroup(policyCard1Layout.createSequentialGroup()
                        .addGap(5, 5, 5)
                        .addGroup(policyCard1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(policyCard1Layout.createSequentialGroup()
                                .addGap(6, 6, 6)
                                .addComponent(policyParticipateBtn))
                            .addComponent(policyTitle1))
                        .addGap(0, 0, Short.MAX_VALUE)))
                .addContainerGap())
        );
        policyCard1Layout.setVerticalGroup(
            policyCard1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(policyCard1Layout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addGroup(policyCard1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(openLbl)
                    .addComponent(titleLbl))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(policyTitle1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(policyParticipateBtn)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        consultationPanel.add(policyCard1);

        policyCard2.setBackground(new java.awt.Color(0, 153, 51));

        openLbl1.setText("Open");

        titleLbl1.setText("Close in 18 days");

        policyTitle2.setText("Title");

        policyParticipateBtn1.setText("Participate Now");
        policyParticipateBtn1.addActionListener(this::policyParticipateBtn1ActionPerformed);

        javax.swing.GroupLayout policyCard2Layout = new javax.swing.GroupLayout(policyCard2);
        policyCard2.setLayout(policyCard2Layout);
        policyCard2Layout.setHorizontalGroup(
            policyCard2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(policyCard2Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(policyCard2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(policyCard2Layout.createSequentialGroup()
                        .addComponent(openLbl1)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 93, Short.MAX_VALUE)
                        .addComponent(titleLbl1))
                    .addGroup(policyCard2Layout.createSequentialGroup()
                        .addGap(5, 5, 5)
                        .addGroup(policyCard2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(policyCard2Layout.createSequentialGroup()
                                .addGap(6, 6, 6)
                                .addComponent(policyParticipateBtn1))
                            .addComponent(policyTitle2))
                        .addGap(0, 0, Short.MAX_VALUE)))
                .addContainerGap())
        );
        policyCard2Layout.setVerticalGroup(
            policyCard2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(policyCard2Layout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addGroup(policyCard2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(openLbl1)
                    .addComponent(titleLbl1))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(policyTitle2)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(policyParticipateBtn1)
                .addContainerGap(19, Short.MAX_VALUE))
        );

        consultationPanel.add(policyCard2);

        policyCard3.setBackground(new java.awt.Color(0, 153, 51));

        openLbl2.setText("Open");

        titleLbl2.setText("Close in 18 days");

        policyTitle3.setText("Title");

        policyParticipateBtn2.setText("Participate Now");
        policyParticipateBtn2.addActionListener(this::policyParticipateBtn2ActionPerformed);

        javax.swing.GroupLayout policyCard3Layout = new javax.swing.GroupLayout(policyCard3);
        policyCard3.setLayout(policyCard3Layout);
        policyCard3Layout.setHorizontalGroup(
            policyCard3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(policyCard3Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(policyCard3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(policyCard3Layout.createSequentialGroup()
                        .addComponent(openLbl2)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 93, Short.MAX_VALUE)
                        .addComponent(titleLbl2))
                    .addGroup(policyCard3Layout.createSequentialGroup()
                        .addGap(5, 5, 5)
                        .addGroup(policyCard3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(policyCard3Layout.createSequentialGroup()
                                .addGap(6, 6, 6)
                                .addComponent(policyParticipateBtn2))
                            .addComponent(policyTitle3))
                        .addGap(0, 0, Short.MAX_VALUE)))
                .addContainerGap())
        );
        policyCard3Layout.setVerticalGroup(
            policyCard3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(policyCard3Layout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addGroup(policyCard3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(openLbl2)
                    .addComponent(titleLbl2))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(policyTitle3)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(policyParticipateBtn2)
                .addContainerGap(584, Short.MAX_VALUE))
        );

        consultationPanel.add(policyCard3);

        policyScroll.setViewportView(consultationPanel);

        javax.swing.GroupLayout panelPolicyLayout = new javax.swing.GroupLayout(panelPolicy);
        panelPolicy.setLayout(panelPolicyLayout);
        panelPolicyLayout.setHorizontalGroup(
            panelPolicyLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelPolicyLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(panelPolicyLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                    .addComponent(policyHeader, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(policyScroll))
                .addContainerGap(19, Short.MAX_VALUE))
        );
        panelPolicyLayout.setVerticalGroup(
            panelPolicyLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelPolicyLayout.createSequentialGroup()
                .addComponent(policyHeader, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(policyScroll, javax.swing.GroupLayout.DEFAULT_SIZE, 892, Short.MAX_VALUE)
                .addContainerGap())
        );

        getContentPane().add(panelPolicy, java.awt.BorderLayout.LINE_END);

        panelProjects.setBackground(new java.awt.Color(204, 204, 204));
        panelProjects.setLayout(new java.awt.BorderLayout());

        headerPanel.setBackground(new java.awt.Color(204, 204, 204));

        infasLbl.setFont(new java.awt.Font("Segoe UI Light", 1, 24)); // NOI18N
        infasLbl.setText("Infastructure Projects");

        javax.swing.GroupLayout headerPanelLayout = new javax.swing.GroupLayout(headerPanel);
        headerPanel.setLayout(headerPanelLayout);
        headerPanelLayout.setHorizontalGroup(
            headerPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(headerPanelLayout.createSequentialGroup()
                .addGap(27, 27, 27)
                .addComponent(infasLbl, javax.swing.GroupLayout.PREFERRED_SIZE, 254, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(728, Short.MAX_VALUE))
        );
        headerPanelLayout.setVerticalGroup(
            headerPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(headerPanelLayout.createSequentialGroup()
                .addGap(28, 28, 28)
                .addComponent(infasLbl, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(34, Short.MAX_VALUE))
        );

        panelProjects.add(headerPanel, java.awt.BorderLayout.PAGE_START);

        panelProjectList.setBackground(new java.awt.Color(0, 204, 51));
        panelProjectList.setLayout(new javax.swing.BoxLayout(panelProjectList, javax.swing.BoxLayout.Y_AXIS));

        project1.setBackground(new java.awt.Color(0, 153, 51));
        project1.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 1, 1, 1));
        project1.setMaximumSize(new java.awt.Dimension(32767, 200));
        project1.setMinimumSize(new java.awt.Dimension(300, 200));
        project1.setPreferredSize(new java.awt.Dimension(600, 200));

        imgPlaceHolder.setBackground(new java.awt.Color(102, 102, 102));

        javax.swing.GroupLayout imgPlaceHolderLayout = new javax.swing.GroupLayout(imgPlaceHolder);
        imgPlaceHolder.setLayout(imgPlaceHolderLayout);
        imgPlaceHolderLayout.setHorizontalGroup(
            imgPlaceHolderLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 155, Short.MAX_VALUE)
        );
        imgPlaceHolderLayout.setVerticalGroup(
            imgPlaceHolderLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 210, Short.MAX_VALUE)
        );

        progressLbl.setText("In Progress");

        TitleLbl.setText("Title");

        locationLbl.setText("Location");

        budgetLbl.setText("Budget");

        dateLbl.setText("Date");

        descriptionArea.setEditable(false);
        descriptionArea.setColumns(20);
        descriptionArea.setLineWrap(true);
        descriptionArea.setRows(5);
        jScrollPane3.setViewportView(descriptionArea);

        javax.swing.GroupLayout project1Layout = new javax.swing.GroupLayout(project1);
        project1.setLayout(project1Layout);
        project1Layout.setHorizontalGroup(
            project1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(project1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(imgPlaceHolder, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(34, 34, 34)
                .addGroup(project1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(progressLbl)
                    .addComponent(TitleLbl)
                    .addComponent(locationLbl)
                    .addGroup(project1Layout.createSequentialGroup()
                        .addComponent(budgetLbl)
                        .addGap(59, 59, 59)
                        .addComponent(dateLbl))
                    .addComponent(jScrollPane3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(576, Short.MAX_VALUE))
        );
        project1Layout.setVerticalGroup(
            project1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(project1Layout.createSequentialGroup()
                .addGap(48, 48, 48)
                .addGroup(project1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(project1Layout.createSequentialGroup()
                        .addComponent(progressLbl)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(TitleLbl)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(locationLbl)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jScrollPane3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addGroup(project1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(budgetLbl)
                            .addComponent(dateLbl)))
                    .addComponent(imgPlaceHolder, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        panelProjectList.add(project1);

        project2.setBackground(new java.awt.Color(0, 153, 51));
        project2.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 1, 1, 1));
        project2.setMaximumSize(new java.awt.Dimension(32767, 200));
        project2.setMinimumSize(new java.awt.Dimension(300, 200));
        project2.setPreferredSize(new java.awt.Dimension(600, 200));

        imgPlaceHolder1.setBackground(new java.awt.Color(102, 102, 102));

        javax.swing.GroupLayout imgPlaceHolder1Layout = new javax.swing.GroupLayout(imgPlaceHolder1);
        imgPlaceHolder1.setLayout(imgPlaceHolder1Layout);
        imgPlaceHolder1Layout.setHorizontalGroup(
            imgPlaceHolder1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 155, Short.MAX_VALUE)
        );
        imgPlaceHolder1Layout.setVerticalGroup(
            imgPlaceHolder1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 210, Short.MAX_VALUE)
        );

        progressLbl1.setText("In Progress");

        TitleLbl1.setText("Title");

        locationLbl1.setText("Location");

        budgetLbl1.setText("Budget");

        dateLbl1.setText("Date");

        descriptionArea1.setEditable(false);
        descriptionArea1.setColumns(20);
        descriptionArea1.setLineWrap(true);
        descriptionArea1.setRows(5);
        jScrollPane4.setViewportView(descriptionArea1);

        javax.swing.GroupLayout project2Layout = new javax.swing.GroupLayout(project2);
        project2.setLayout(project2Layout);
        project2Layout.setHorizontalGroup(
            project2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(project2Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(imgPlaceHolder1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(34, 34, 34)
                .addGroup(project2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(progressLbl1)
                    .addComponent(TitleLbl1)
                    .addComponent(locationLbl1)
                    .addGroup(project2Layout.createSequentialGroup()
                        .addComponent(budgetLbl1)
                        .addGap(59, 59, 59)
                        .addComponent(dateLbl1))
                    .addComponent(jScrollPane4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(570, Short.MAX_VALUE))
        );
        project2Layout.setVerticalGroup(
            project2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(project2Layout.createSequentialGroup()
                .addGap(48, 48, 48)
                .addGroup(project2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(project2Layout.createSequentialGroup()
                        .addComponent(progressLbl1)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(TitleLbl1)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(locationLbl1)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jScrollPane4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addGroup(project2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(budgetLbl1)
                            .addComponent(dateLbl1)))
                    .addComponent(imgPlaceHolder1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        panelProjectList.add(project2);

        project3.setBackground(new java.awt.Color(0, 153, 51));
        project3.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 1, 1, 1));
        project3.setMaximumSize(new java.awt.Dimension(32767, 200));
        project3.setMinimumSize(new java.awt.Dimension(300, 200));
        project3.setPreferredSize(new java.awt.Dimension(600, 200));

        imgPlaceHolder2.setBackground(new java.awt.Color(102, 102, 102));

        javax.swing.GroupLayout imgPlaceHolder2Layout = new javax.swing.GroupLayout(imgPlaceHolder2);
        imgPlaceHolder2.setLayout(imgPlaceHolder2Layout);
        imgPlaceHolder2Layout.setHorizontalGroup(
            imgPlaceHolder2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 155, Short.MAX_VALUE)
        );
        imgPlaceHolder2Layout.setVerticalGroup(
            imgPlaceHolder2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 210, Short.MAX_VALUE)
        );

        progressLbl2.setText("In Progress");

        TitleLbl2.setText("Title");

        locationLbl2.setText("Location");

        budgetLbl2.setText("Budget");

        dateLbl2.setText("Date");

        descriptionArea2.setEditable(false);
        descriptionArea2.setColumns(20);
        descriptionArea2.setLineWrap(true);
        descriptionArea2.setRows(5);
        jScrollPane5.setViewportView(descriptionArea2);

        javax.swing.GroupLayout project3Layout = new javax.swing.GroupLayout(project3);
        project3.setLayout(project3Layout);
        project3Layout.setHorizontalGroup(
            project3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(project3Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(imgPlaceHolder2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(34, 34, 34)
                .addGroup(project3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(progressLbl2)
                    .addComponent(TitleLbl2)
                    .addComponent(locationLbl2)
                    .addGroup(project3Layout.createSequentialGroup()
                        .addComponent(budgetLbl2)
                        .addGap(59, 59, 59)
                        .addComponent(dateLbl2))
                    .addComponent(jScrollPane5, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(576, Short.MAX_VALUE))
        );
        project3Layout.setVerticalGroup(
            project3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(project3Layout.createSequentialGroup()
                .addGap(48, 48, 48)
                .addGroup(project3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(project3Layout.createSequentialGroup()
                        .addComponent(progressLbl2)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(TitleLbl2)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(locationLbl2)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jScrollPane5, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addGroup(project3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(budgetLbl2)
                            .addComponent(dateLbl2)))
                    .addComponent(imgPlaceHolder2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        panelProjectList.add(project3);

        project4.setBackground(new java.awt.Color(0, 153, 51));
        project4.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 1, 1, 1));
        project4.setMaximumSize(new java.awt.Dimension(32767, 200));
        project4.setMinimumSize(new java.awt.Dimension(300, 200));
        project4.setPreferredSize(new java.awt.Dimension(600, 200));

        imgPlaceHolder3.setBackground(new java.awt.Color(102, 102, 102));

        javax.swing.GroupLayout imgPlaceHolder3Layout = new javax.swing.GroupLayout(imgPlaceHolder3);
        imgPlaceHolder3.setLayout(imgPlaceHolder3Layout);
        imgPlaceHolder3Layout.setHorizontalGroup(
            imgPlaceHolder3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 155, Short.MAX_VALUE)
        );
        imgPlaceHolder3Layout.setVerticalGroup(
            imgPlaceHolder3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 210, Short.MAX_VALUE)
        );

        progressLbl3.setText("In Progress");

        TitleLbl3.setText("Title");

        locationLbl3.setText("Location");

        budgetLbl3.setText("Budget");

        dateLbl3.setText("Date");

        descriptionArea3.setEditable(false);
        descriptionArea3.setColumns(20);
        descriptionArea3.setLineWrap(true);
        descriptionArea3.setRows(5);
        jScrollPane6.setViewportView(descriptionArea3);

        javax.swing.GroupLayout project4Layout = new javax.swing.GroupLayout(project4);
        project4.setLayout(project4Layout);
        project4Layout.setHorizontalGroup(
            project4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(project4Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(imgPlaceHolder3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(34, 34, 34)
                .addGroup(project4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(progressLbl3)
                    .addGroup(project4Layout.createSequentialGroup()
                        .addComponent(budgetLbl3)
                        .addGap(59, 59, 59)
                        .addComponent(dateLbl3))
                    .addComponent(TitleLbl3)
                    .addComponent(locationLbl3)
                    .addComponent(jScrollPane6, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(576, Short.MAX_VALUE))
        );
        project4Layout.setVerticalGroup(
            project4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(project4Layout.createSequentialGroup()
                .addGap(48, 48, 48)
                .addGroup(project4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(project4Layout.createSequentialGroup()
                        .addComponent(progressLbl3)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(TitleLbl3)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(locationLbl3)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jScrollPane6, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addGroup(project4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(budgetLbl3)
                            .addComponent(dateLbl3)))
                    .addComponent(imgPlaceHolder3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        panelProjectList.add(project4);

        projectsPagesBtn.setBackground(new java.awt.Color(0, 102, 0));
        projectsPagesBtn.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 1, 1, 1));

        javax.swing.GroupLayout projectsPagesBtnLayout = new javax.swing.GroupLayout(projectsPagesBtn);
        projectsPagesBtn.setLayout(projectsPagesBtnLayout);
        projectsPagesBtnLayout.setHorizontalGroup(
            projectsPagesBtnLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 1005, Short.MAX_VALUE)
        );
        projectsPagesBtnLayout.setVerticalGroup(
            projectsPagesBtnLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 101, Short.MAX_VALUE)
        );

        panelProjectList.add(projectsPagesBtn);

        jScrollPane1.setViewportView(panelProjectList);

        panelProjects.add(jScrollPane1, java.awt.BorderLayout.CENTER);

        getContentPane().add(panelProjects, java.awt.BorderLayout.CENTER);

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

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void budgetBoxActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_budgetBoxActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_budgetBoxActionPerformed

    private void addBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_addBtnActionPerformed
        String action = (String) JOptionPane.showInputDialog(
                this, "Choose an action:", "Projects",
                JOptionPane.PLAIN_MESSAGE, null,
                //drop down for user to select what they want to do 
                new String[]{"Add New Project", "Edit Budget & Status"}, "Add New Project"); //Add new is default
        if(action == null) return;

        if(action.equals("Add New Project")){
            String title = JOptionPane.showInputDialog(this, "Project Title:"); //input project title
            if(title == null || title.trim().isEmpty()) return;

            String desc = JOptionPane.showInputDialog(this, "Description:");
            if(desc == null || desc.trim().isEmpty()) return; //field to input description

            String budgetStr = JOptionPane.showInputDialog(this, "Budget (£):", "15000000");//input for budget
            if(budgetStr == null) return;

            try{
                //dropdown with options for the status of the project
                double budget = Double.parseDouble(budgetStr.trim());
                String status = (String) JOptionPane.showInputDialog(this, "Status:", "Status",
                        JOptionPane.PLAIN_MESSAGE, null,
                        new String[]{"On going", "Planning", "Completed", "On Hold"}, "On going");
                //dropdown options with available locations 
                //should they be able to add a new location??
                String location = (String) JOptionPane.showInputDialog(this, "Location:", "Location",
                        JOptionPane.PLAIN_MESSAGE, null,
                        new String[]{"Kildare", "Dublin", "Galway", "Cork"}, "Dublin");
                //dropdown with the types options
                String type = (String) JOptionPane.showInputDialog(this, "Type:", "Type",
                        JOptionPane.PLAIN_MESSAGE, null,
                        new String[]{"Roads", "Bridges", "Railways", "Water"}, "Roads");
                //dropdown for selecting the sectors 
                //allow new sectors??
                String sector = (String) JOptionPane.showInputDialog(this, "Sector:", "Sector",
                        JOptionPane.PLAIN_MESSAGE, null,
                        new String[]{"Transport", "Utilities"}, "Transport");
                if(status == null || location == null || type == null || sector == null) return;
                
                //adds the new project to the ArrayList
                masterProjects.add(new InfaProject(title.trim(), status, location, desc.trim(), type, sector, budget));
                filtering();
                //calling method to save into local file after the new project is added.
                saveProjectToFile();
            }catch(NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Invalid budget number.");
            }
        } else{
            //if editing an exsiting project
            //only edit the status and the budget
            if(masterProjects.isEmpty()) return;
            InfaProject selected = (InfaProject) JOptionPane.showInputDialog(this, "Select project:", "Edit Project",
                    JOptionPane.PLAIN_MESSAGE, null, masterProjects.toArray(), masterProjects.get(0));
            if(selected == null) return;

            String newStatus = (String) JOptionPane.showInputDialog(this, "New Status:", "Update Status",
                    JOptionPane.PLAIN_MESSAGE, null, //dropdown with options to select new status of project
                    new String[]{"On going", "Planning", "Completed", "On Hold"}, selected.getStatus());
            String newBudgetStr = JOptionPane.showInputDialog(this, "New Budget (£):",
                    String.format("%.0f", selected.getBudget()));
            if(newStatus == null || newBudgetStr == null) return;

            try{
                selected.setStatus(newStatus);
                selected.setBudget(Double.parseDouble(newBudgetStr.trim()));
                filtering();
                //calling method to save new project to the local file. 
                saveProjectToFile();
            }catch(NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Invalid budget number.");
            }
        }
        
    
    }//GEN-LAST:event_addBtnActionPerformed

    // -- NAVIGATION BAR FUNCTIONALITY -- //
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

    // -- END OF NAVIGATION FUNCTIONALITY -- //
    
    // -- POP UP BUTTONS AND DELETE FOR POLICY SECTIONS -- //
    private void policyParticipateBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_policyParticipateBtnActionPerformed
        if (masterPolicies.size() > 0){
           participationPopup(masterPolicies.get(0));
        }
    }//GEN-LAST:event_policyParticipateBtnActionPerformed

    private void policyParticipateBtn1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_policyParticipateBtn1ActionPerformed
        if (masterPolicies.size() > 1){
            participationPopup(masterPolicies.get(0));
        }
    }//GEN-LAST:event_policyParticipateBtn1ActionPerformed

    private void policyParticipateBtn2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_policyParticipateBtn2ActionPerformed
        if (masterPolicies.size() > 2){
            participationPopup(masterPolicies.get(0));
        }
    }//GEN-LAST:event_policyParticipateBtn2ActionPerformed

    private void applyFiltersBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_applyFiltersBtnActionPerformed
        filtering();
    }//GEN-LAST:event_applyFiltersBtnActionPerformed

    private void clearBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_clearBtnActionPerformed
        projectDropdown.setSelectedIndex(0);
        sectorsDropdown.setSelectedIndex(0);
        locationBox.setSelectedIndex(0);
        budgetBox.setSelectedIndex(0);
        allStatus.setSelected(true);
        filtering();
        saveProjectToFile();
    }//GEN-LAST:event_clearBtnActionPerformed
    
    //why are u dissapearing??
    private void deleteBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_deleteBtnActionPerformed
        if(masterPolicies.isEmpty()){
            JOptionPane.showMessageDialog(this, "There are no polices to delete");
            
        }
        
        //convert the array list into a plain array
        //JOptionPane excepts an array object for dropdowns
        PolicyConsult[] policyArray = masterPolicies.toArray(new PolicyConsult[0]); //fit the size of masterPolicies
        PolicyConsult selected = (PolicyConsult) JOptionPane.showInputDialog(
                //set the parent component for the pop up 
                //center over the window and block intercation until dismissed.
                this,
                "Selcted a Policy to remove:",
                "Delete Policy",
                JOptionPane.WARNING_MESSAGE,
                //using default Swing icon
                null,
                //present the user with the list of choices
                policyArray,
                policyArray[0]                
        );
        if (selected != null){
            masterPolicies.remove(selected);
            syncPolicies();
            JOptionPane.showMessageDialog(this, "Removed Policy: " + selected.getTitle());
        }
    }//GEN-LAST:event_deleteBtnActionPerformed

    private void homeBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_homeBtnActionPerformed
        MainDashboard mainDash = new MainDashboard();
        mainDash.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_homeBtnActionPerformed

    private void feedbackBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_feedbackBtnActionPerformed
        AuditFeedbackForm feedbackForm = new AuditFeedbackForm();
        feedbackForm.setVisible(true);
        this.dispose(); 
    }//GEN-LAST:event_feedbackBtnActionPerformed

    private void instBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_instBtnActionPerformed
        InstitutionViewerFrame viewerFrame = new InstitutionViewerFrame();
        viewerFrame.setVisible(true); //Make the GUI frame visible on the screen
        this.dispose();
    }//GEN-LAST:event_instBtnActionPerformed
    // -- END OF BUTTONS FOR POLCIY CONSULT SECTION -- //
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
        java.awt.EventQueue.invokeLater(() -> new InfrastructurePolicyHub().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JMenuBar MenuBar;
    private javax.swing.JLabel TitleLbl;
    private javax.swing.JLabel TitleLbl1;
    private javax.swing.JLabel TitleLbl2;
    private javax.swing.JLabel TitleLbl3;
    private javax.swing.JButton addBtn;
    private javax.swing.JCheckBox allStatus;
    private javax.swing.JButton applyFiltersBtn;
    private javax.swing.JMenuItem auditFeedback;
    private javax.swing.JComboBox<String> budgetBox;
    private javax.swing.JLabel budgetLbl;
    private javax.swing.JLabel budgetLbl1;
    private javax.swing.JLabel budgetLbl2;
    private javax.swing.JLabel budgetLbl3;
    private javax.swing.JButton clearBtn;
    private javax.swing.JCheckBox completed;
    private javax.swing.JPanel consultationPanel;
    private javax.swing.JMenuItem dashboard;
    private javax.swing.JLabel dateLbl;
    private javax.swing.JLabel dateLbl1;
    private javax.swing.JLabel dateLbl2;
    private javax.swing.JLabel dateLbl3;
    private javax.swing.JButton deleteBtn;
    private javax.swing.JTextArea descriptionArea;
    private javax.swing.JTextArea descriptionArea1;
    private javax.swing.JTextArea descriptionArea2;
    private javax.swing.JTextArea descriptionArea3;
    private javax.swing.JMenuItem donations;
    private javax.swing.JButton feedbackBtn;
    private javax.swing.JLabel filterBudgetLbl;
    private javax.swing.JLabel filterLocationLbl;
    private javax.swing.JLabel filtersLbl;
    private javax.swing.JMenu globalPeace;
    private javax.swing.JPanel headerPanel;
    private javax.swing.JButton homeBtn;
    private javax.swing.JPanel imgPlaceHolder;
    private javax.swing.JPanel imgPlaceHolder1;
    private javax.swing.JPanel imgPlaceHolder2;
    private javax.swing.JPanel imgPlaceHolder3;
    private javax.swing.JLabel infasLbl;
    private javax.swing.JMenuItem infastructurePolicy;
    private javax.swing.JMenuItem info;
    private javax.swing.JButton instBtn;
    private javax.swing.JMenuItem jMenuItem1;
    private javax.swing.JMenuItem jMenuItem2;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JScrollPane jScrollPane4;
    private javax.swing.JScrollPane jScrollPane5;
    private javax.swing.JScrollPane jScrollPane6;
    private javax.swing.JMenu justice;
    private javax.swing.JComboBox<String> locationBox;
    private javax.swing.JLabel locationLbl;
    private javax.swing.JLabel locationLbl1;
    private javax.swing.JLabel locationLbl2;
    private javax.swing.JLabel locationLbl3;
    private javax.swing.JMenu main;
    private javax.swing.JMenuItem metricViewer;
    private javax.swing.JCheckBox onGoing;
    private javax.swing.JCheckBox onHold;
    private javax.swing.JLabel openLbl;
    private javax.swing.JLabel openLbl1;
    private javax.swing.JLabel openLbl2;
    private javax.swing.JPanel panelFilters;
    private javax.swing.JPanel panelFooter;
    private javax.swing.JPanel panelPolicy;
    private javax.swing.JPanel panelProjectList;
    private javax.swing.JPanel panelProjects;
    private javax.swing.JCheckBox planning;
    private javax.swing.JPanel policyCard1;
    private javax.swing.JPanel policyCard2;
    private javax.swing.JPanel policyCard3;
    private javax.swing.JPanel policyHeader;
    private javax.swing.JLabel policyLbl;
    private javax.swing.JButton policyParticipateBtn;
    private javax.swing.JButton policyParticipateBtn1;
    private javax.swing.JButton policyParticipateBtn2;
    private javax.swing.ButtonGroup policyRadionBtn;
    private javax.swing.JScrollPane policyScroll;
    private javax.swing.JLabel policyTitle1;
    private javax.swing.JLabel policyTitle2;
    private javax.swing.JLabel policyTitle3;
    private javax.swing.JLabel progressLbl;
    private javax.swing.JLabel progressLbl1;
    private javax.swing.JLabel progressLbl2;
    private javax.swing.JLabel progressLbl3;
    private javax.swing.JPanel project1;
    private javax.swing.JPanel project2;
    private javax.swing.JPanel project3;
    private javax.swing.JPanel project4;
    private javax.swing.JComboBox<String> projectDropdown;
    private javax.swing.JLabel projectLbl;
    private javax.swing.JPanel projectsPagesBtn;
    private javax.swing.JComboBox<String> sectorsDropdown;
    private javax.swing.JLabel sectorsLbl;
    private javax.swing.JLabel statusLbl;
    private javax.swing.JMenu strongInstitutions;
    private javax.swing.JLabel titleLbl;
    private javax.swing.JLabel titleLbl1;
    private javax.swing.JLabel titleLbl2;
    // End of variables declaration//GEN-END:variables
}
