package com.github.smain8413.cmsm.ui;

import com.google.gson.internal.bind.JsonTreeReader;
import net.minecraft.client.gui.DrawableHelper;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.client.gui.widget.TextFieldWidget;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.server.world.ServerTickScheduler;
import net.minecraft.text.LiteralText;
import net.minecraft.text.MutableText;
import net.minecraft.text.TranslatableText;
import net.minecraft.util.math.Matrix4f;

import java.awt.*;
import java.io.IOException;
import java.io.OutputStream;
import java.util.ArrayList;

//last working on the structures being edited for all filters instead of just one

public class StructurePreferenceScreen extends Screen {

    Screen parent;
    private TextFieldWidget distanceField;
    private TextFieldWidget distanceField2;
    private TextFieldWidget distanceField3;
    private TextFieldWidget distanceField4;
    private TextFieldWidget distanceField5;
    private TextFieldWidget distanceField6;
    private TextFieldWidget distanceField7;
    private TextFieldWidget distanceField8;
    int numFilters = 1;
    int currentFilter = 1;

    String[] structuresArray = {"Desert Pyramid", "Swamp Hut", "Igloo", "Village", "Ocean Ruin", "Shipwreck", "Monument", "Mansion", "Pillager Outpost", "Ruined Portal", "Ruined Nether Portal", "Buried Treasure", "Mineshaft", "Desert Well", "Fortress", "Bastion Remnant"};

    int[] numStructuresArray = {1, 1, 1, 1, 1, 1, 1, 1};

    int[] index1 = {0,0,0,0,0,0,0,0};
    int[] index2 = {0,0,0,0,0,0,0,0};
    int[] index3 = {0,0,0,0,0,0,0,0};
    int[] index4 = {0,0,0,0,0,0,0,0};
    int[] index5 = {0,0,0,0,0,0,0,0};
    int[] index6 = {0,0,0,0,0,0,0,0};
    int[] index7 = {0,0,0,0,0,0,0,0};
    int[] index8 = {0,0,0,0,0,0,0,0};

    int clickNum1 = 0;
    int clickNum2 = 0;
    int clickNum3 = 0;
    int clickNum4 = 0;
    int clickNum5 = 0;
    int clickNum6 = 0;
    int clickNum7 = 0;
    int clickNum8 = 0;

    String title1 = structuresArray[index1[0]];
    String title2 = structuresArray[index2[0]];
    String title3 = structuresArray[index3[0]];
    String title4 = structuresArray[index4[0]];
    String title5 = structuresArray[index5[0]];
    String title6 = structuresArray[index6[0]];
    String title7 = structuresArray[index7[0]];
    String title8 = structuresArray[index8[0]];

    int [] distances1 = {0,0,0,0,0,0,0,0};
    int [] distances2 = {0,0,0,0,0,0,0,0};
    int [] distances3 = {0,0,0,0,0,0,0,0};
    int [] distances4 = {0,0,0,0,0,0,0,0};
    int [] distances5 = {0,0,0,0,0,0,0,0};
    int [] distances6 = {0,0,0,0,0,0,0,0};
    int [] distances7 = {0,0,0,0,0,0,0,0};
    int [] distances8 = {0,0,0,0,0,0,0,0};



    ButtonWidget structure1;
    ButtonWidget structure2;
    ButtonWidget structure3;
    ButtonWidget structure4;
    ButtonWidget structure5;
    ButtonWidget structure6;
    ButtonWidget structure7;
    ButtonWidget structure8;


    ButtonWidget filter1 = new ButtonWidget(30, 40, 100, 20, new LiteralText("Filter 1"), button ->{
        System.out.println("Filter 1 clicked");
        currentFilter = 1;
        this.filterChange();
    });
    ButtonWidget filter2 = new ButtonWidget(30, 65, 100, 20, new LiteralText("Filter 2"), button ->{
        System.out.println("Filter 2 selected");
        currentFilter = 2;
        this.filterChange();
    });
    ButtonWidget filter3 = new ButtonWidget(30, 90, 100, 20, new LiteralText("Filter 3"), button -> {
        System.out.println("Filter 3 selected");
        currentFilter = 3;
        this.filterChange();
    });
    ButtonWidget filter4 = new ButtonWidget(30, 115, 100, 20, new LiteralText("Filter 4"), button -> {
        System.out.println("Filter 4 selected");
        currentFilter = 4;
        this.filterChange();
    });
    ButtonWidget filter5 = new ButtonWidget(30, 140, 100, 20, new LiteralText("Filter 5"), button -> {
        System.out.println("Filter 5 selected");
        currentFilter = 5;
        this.filterChange();
    });
    ButtonWidget filter6 = new ButtonWidget(30, 165, 100, 20, new LiteralText("Filter 6"), button -> {
        System.out.println("Filter 6 selected");
        currentFilter = 6;
        this.filterChange();
    });
    ButtonWidget filter7 = new ButtonWidget(30, 190, 100, 20, new LiteralText("Filter 7"), button -> {
        System.out.println("Filter 7 selected");
        currentFilter = 7;
        this.filterChange();
    });
    ButtonWidget filter8 = new ButtonWidget(30, 215, 100, 20, new LiteralText("Filter 8"), button -> {
        System.out.println("Filter 8 selected");
        currentFilter = 8;
        this.filterChange();
    });

    ButtonWidget leftArrow2;
    ButtonWidget rightArrow2;
    ButtonWidget leftArrow3;
    ButtonWidget rightArrow3;
    ButtonWidget leftArrow4;
    ButtonWidget rightArrow4;
    ButtonWidget leftArrow5;
    ButtonWidget rightArrow5;
    ButtonWidget leftArrow6;
    ButtonWidget rightArrow6;
    ButtonWidget leftArrow7;
    ButtonWidget rightArrow7;
    ButtonWidget leftArrow8;
    ButtonWidget rightArrow8;

    ButtonWidget rightStructure1;
    ButtonWidget leftStructure1;
    ButtonWidget rightStructure2;
    ButtonWidget leftStructure2;
    ButtonWidget rightStructure3;
    ButtonWidget leftStructure3;
    ButtonWidget rightStructure4;
    ButtonWidget leftStructure4;
    ButtonWidget rightStructure5;
    ButtonWidget leftStructure5;
    ButtonWidget rightStructure6;
    ButtonWidget leftStructure6;
    ButtonWidget rightStructure7;
    ButtonWidget leftStructure7;
    ButtonWidget rightStructure8;
    ButtonWidget leftStructure8;

    ButtonWidget structureDisplay1;
    ButtonWidget structureDisplay2;
    ButtonWidget structureDisplay3;
    ButtonWidget structureDisplay4;
    ButtonWidget structureDisplay5;
    ButtonWidget structureDisplay6;
    ButtonWidget structureDisplay7;
    ButtonWidget structureDisplay8;

    String[] options1 = new String[9];
    String[] options2 = new String[9];
    String[] options3 = new String[9];
    String[] options4 = new String[9];
    String[] options5 = new String[9];
    String[] options6 = new String[9];
    String[] options7 = new String[9];
    String[] options8 = new String[9];


    String fromTitle1 = "Spawn";
    String fromTitle2 = "Spawn";
    String fromTitle3 = "Spawn";
    String fromTitle4 = "Spawn";
    String fromTitle5 = "Spawn";
    String fromTitle6 = "Spawn";
    String fromTitle7 = "Spawn";
    String fromTitle8 = "Spawn";

    int fromClickNum1 = 0;
    int fromClickNum2 = 0;
    int fromClickNum3 = 0;
    int fromClickNum4 = 0;
    int fromClickNum5 = 0;
    int fromClickNum6 = 0;
    int fromClickNum7 = 0;
    int fromClickNum8 = 0;

    int[] fromIndex1 = new int[8];
    int[] fromIndex2 = new int[8];
    int[] fromIndex3 = new int[8];
    int[] fromIndex4 = new int[8];
    int[] fromIndex5 = new int[8];
    int[] fromIndex6 = new int[8];
    int[] fromIndex7 = new int[8];
    int[] fromIndex8 = new int[8];




    public StructurePreferenceScreen(Screen parent){
        super(new LiteralText("Structure Filters"));
        this.parent = parent;
    }

    public void render(MatrixStack matrices, int mouseX, int mouseY, float delta){
        //MatrixStack.Entry entry = matrices.peek();
        //Matrix4f modelMatrix = entry.getModel();
        this.renderBackground(matrices);
        //this.drawCenteredText(matrices, this.textRenderer, this.title, this.width/2, 20, 0xFFFFFFFF);
        this.distanceField.render(matrices, mouseX, mouseY, delta);
        this.distanceField2.render(matrices, mouseX, mouseY, delta);
        this.distanceField3.render(matrices, mouseX, mouseY, delta);
        DrawableHelper.fill(matrices, 135,40, this.width - 5, this.height - 5, 0x80000000);
        super.render(matrices, mouseX, mouseY, delta);


        if (numFilters >= 1){
            filter1.active = true;
            filter1.visible = true;
        }
        else {
            filter1.active = false;
            filter1.visible = false;
        }

        if (numFilters >= 2){
            filter2.active = true;
            filter2.visible = true;
        }
        else {
            filter2.active = false;
            filter2.visible = false;
        }

        if (numFilters >= 3){
            filter3.active = true;
            filter3.visible = true;
        }
        else {
            filter3.active = false;
            filter3.visible = false;
        }

        if (numFilters >= 4){
            filter4.active = true;
            filter4.visible = true;
        }
        else {
            filter4.active = false;
            filter4.visible = false;
        }

        if (numFilters >= 5){
            filter5.active = true;
            filter5.visible = true;
        }
        else {
            filter5.active = false;
            filter5.visible = false;
        }

        if (numFilters >= 6){
            filter6.active = true;
            filter6.visible = true;
        }
        else {
            filter6.active = false;
            filter6.visible = false;
        }

        if (numFilters >= 7){
            filter7.active = true;
            filter7.visible = true;
        }
        else {
            filter7.active = false;
            filter7.visible = false;
        }

        if (numFilters >= 8){
            filter8.active = true;
            filter8.visible = true;
        }
        else {
            filter8.active = false;
            filter8.visible = false;
        }



        if (currentFilter == 1){
            updateStructuresButtons(0);
            //DrawableHelper.fill(matrices, 27,37, 133, 63, 0x80000000);
            title1 = structuresArray[index1[0]];
            structure1.setMessage(new LiteralText(title1));
            options1[1] = title1;
            fromTitle1 = options1[fromIndex1[0]];
            structureDisplay1.setMessage(new LiteralText(fromTitle1));
            if (numStructuresArray[0] >= 2){
                title2 = structuresArray[index1[1]];
                structure2.setMessage(new LiteralText(title2));
                options1[2] = title2;
                fromTitle2 = options1[fromIndex1[1]];
                structureDisplay2.setMessage(new LiteralText(fromTitle2));
            }
            if (numStructuresArray[0] >= 3){
                title3 = structuresArray[index1[2]];
                structure3.setMessage(new LiteralText(title3));
                options1[3] = title3;
                fromTitle3 = options1[fromIndex1[2]];
                structureDisplay3.setMessage(new LiteralText(fromTitle3));
            }

//            title3 = structuresArray[index1[2]];
//            structure3.setMessage(new LiteralText(title3));
//            title4 = structuresArray[index1[3]];
//            structure4.setMessage(new LiteralText(title4));
//            title5 = structuresArray[index1[4]];
//            structure5.setMessage(new LiteralText(title5));
//            title6 = structuresArray[index1[5]];
//            structure6.setMessage(new LiteralText(title6));
//            title7 = structuresArray[index1[6]];
//            structure7.setMessage(new LiteralText(title7));
//            title8 = structuresArray[index1[7]];
//            structure8.setMessage(new LiteralText(title8));

        }
        else if (currentFilter == 2){
            updateStructuresButtons(1);
            title1 = structuresArray[index2[0]];
            structure1.setMessage(new LiteralText(title1));
            fromTitle1 = options1[fromIndex2[0]];
            structureDisplay1.setMessage(new LiteralText(fromTitle1));
            if (numStructuresArray[1] >= 2){
                title2 = structuresArray[index2[1]];
                structure2.setMessage(new LiteralText(title2));
                options2[2] = title2;
                fromTitle2 = options2[fromIndex2[1]];
                structureDisplay2.setMessage(new LiteralText(fromTitle2));
            }
            if (numStructuresArray[1] >= 2){
                title3 = structuresArray[index2[2]];
                structure3.setMessage(new LiteralText(title3));
                options2[3] = title3;
                fromTitle3 = options2[fromIndex2[2]];
                structureDisplay3.setMessage(new LiteralText(fromTitle3));
            }
        }
        else if (currentFilter == 3){
            updateStructuresButtons(2);
            title1 = structuresArray[index3[0]];
            structure1.setMessage(new LiteralText(title1));
            title2 = structuresArray[index3[1]];
            structure2.setMessage(new LiteralText(title2));
            if (numStructuresArray[2] >= 2){
                title2 = structuresArray[index3[1]];
                structure2.setMessage(new LiteralText(title2));
                options3[2] = title2;
                fromTitle2 = options3[fromIndex3[1]];
                structureDisplay2.setMessage(new LiteralText(fromTitle2));
            }
            if (numStructuresArray[1] >= 2){
                title3 = structuresArray[index3[2]];
                structure3.setMessage(new LiteralText(title3));
                options3[3] = title3;
                fromTitle3 = options3[fromIndex3[2]];
                structureDisplay3.setMessage(new LiteralText(fromTitle3));
            }
        }
        else if (currentFilter == 4){
            updateStructuresButtons(3);
            title1 = structuresArray[index4[0]];
            structure1.setMessage(new LiteralText(title1));
            title2 = structuresArray[index4[1]];
            structure2.setMessage(new LiteralText(title2));
            if (numStructuresArray[3] >= 2){
                title2 = structuresArray[index4[1]];
                structure2.setMessage(new LiteralText(title2));
                options4[2] = title2;
                fromTitle2 = options4[fromIndex4[1]];
                structureDisplay2.setMessage(new LiteralText(fromTitle2));
            }
            if (numStructuresArray[3] >= 2){
                title3 = structuresArray[index4[2]];
                structure3.setMessage(new LiteralText(title3));
                options4[3] = title3;
                fromTitle3 = options4[fromIndex4[2]];
                structureDisplay3.setMessage(new LiteralText(fromTitle3));
            }
        }
        else if (currentFilter == 5){
            updateStructuresButtons(4);
            title1 = structuresArray[index5[0]];
            structure1.setMessage(new LiteralText(title1));
            title2 = structuresArray[index5[1]];
            structure2.setMessage(new LiteralText(title2));
            if (numStructuresArray[4] >= 2){
                title2 = structuresArray[index5[1]];
                structure2.setMessage(new LiteralText(title2));
                options5[2] = title2;
                fromTitle2 = options5[fromIndex5[1]];
                structureDisplay2.setMessage(new LiteralText(fromTitle2));
            }
            if (numStructuresArray[4] >= 2){
                title3 = structuresArray[index5[2]];
                structure3.setMessage(new LiteralText(title3));
                options5[3] = title3;
                fromTitle3 = options5[fromIndex5[2]];
                structureDisplay3.setMessage(new LiteralText(fromTitle3));
            }
        }
        else if (currentFilter == 6){
            updateStructuresButtons(5);
            title1 = structuresArray[index6[0]];
            structure1.setMessage(new LiteralText(title1));
            title2 = structuresArray[index6[1]];
            structure2.setMessage(new LiteralText(title2));
            if (numStructuresArray[5] >= 2){
                title2 = structuresArray[index6[1]];
                structure2.setMessage(new LiteralText(title2));
                options6[2] = title2;
                fromTitle2 = options6[fromIndex6[1]];
                structureDisplay2.setMessage(new LiteralText(fromTitle2));
            }
            if (numStructuresArray[5] >= 2){
                title3 = structuresArray[index6[2]];
                structure3.setMessage(new LiteralText(title3));
                options6[3] = title3;
                fromTitle3 = options6[fromIndex6[2]];
                structureDisplay3.setMessage(new LiteralText(fromTitle3));
            }
        }
        else if (currentFilter == 7){
            updateStructuresButtons(6);
            title1 = structuresArray[index7[0]];
            structure1.setMessage(new LiteralText(title1));
            title2 = structuresArray[index7[1]];
            structure2.setMessage(new LiteralText(title2));
            if (numStructuresArray[6] >= 2){
                title2 = structuresArray[index7[1]];
                structure2.setMessage(new LiteralText(title2));
                options7[2] = title2;
                fromTitle2 = options7[fromIndex7[1]];
                structureDisplay2.setMessage(new LiteralText(fromTitle2));
            }
            if (numStructuresArray[6] >= 2){
                title3 = structuresArray[index7[2]];
                structure3.setMessage(new LiteralText(title3));
                options7[3] = title3;
                fromTitle3 = options7[fromIndex7[2]];
                structureDisplay3.setMessage(new LiteralText(fromTitle3));
            }
        }
        else if (currentFilter == 8){
            updateStructuresButtons(7);
            title1 = structuresArray[index8[0]];
            structure1.setMessage(new LiteralText(title1));
            title2 = structuresArray[index8[1]];
            structure2.setMessage(new LiteralText(title2));
            if (numStructuresArray[7] >= 2){
                title2 = structuresArray[index8[1]];
                structure2.setMessage(new LiteralText(title2));
                options8[2] = title2;
                fromTitle2 = options8[fromIndex8[1]];
                structureDisplay2.setMessage(new LiteralText(fromTitle2));
            }
            if (numStructuresArray[7] >= 2){
                title3 = structuresArray[index8[2]];
                structure3.setMessage(new LiteralText(title3));
                options8[3] = title3;
                fromTitle3 = options8[fromIndex8[2]];
                structureDisplay3.setMessage(new LiteralText(fromTitle3));
            }
        }


        if (!distanceField.getText().isEmpty()){
            if (currentFilter == 1){
                distances1[0] = Integer.parseInt(this.distanceField.getText());
                if (distances1[0] > 2048){
                    distances1[0] = 2048;
                    distanceField.setText("2048");
                }

            }
            else if (currentFilter == 2){
                distances2[0] = Integer.parseInt(this.distanceField.getText());
                if (distances2[0] > 2048){
                    distances2[0] = 2048;
                    distanceField.setText("2048");
                }
            }
            else if (currentFilter == 3){
                distances3[0] = Integer.parseInt(this.distanceField.getText());
                if (distances3[0] > 2048){
                    distances3[0] = 2048;
                    distanceField.setText("2048");
                }
            }
            else if (currentFilter == 4){
                distances4[0] = Integer.parseInt(this.distanceField.getText());
                if (distances4[0] > 2048){
                    distances4[0] = 2048;
                    distanceField.setText("2048");
                }
            }
            else if (currentFilter == 5){
                distances5[0] = Integer.parseInt(this.distanceField.getText());
                if (distances5[0] > 2048){
                    distances5[0] = 2048;
                    distanceField.setText("2048");
                }
            }
            else if (currentFilter == 6){
                distances6[0] = Integer.parseInt(this.distanceField.getText());
                if (distances6[0] > 2048){
                    distances6[0] = 2048;
                    distanceField.setText("2048");
                }
            }
            else if (currentFilter == 7){
                distances7[0] = Integer.parseInt(this.distanceField.getText());
                if (distances7[0] > 2048){
                    distances7[0] = 2048;
                    distanceField.setText("2048");
                }
            }
            else if (currentFilter == 8){
                distances8[0] = Integer.parseInt(this.distanceField.getText());
                if (distances8[0] > 2048){
                    distances8[0] = 2048;
                    distanceField.setText("2048");
                }
            }
        }

        if (!distanceField2.getText().isEmpty()){
            if (currentFilter == 1){
                distances1[1] = Integer.parseInt(this.distanceField2.getText());
                if (distances1[1] > 2048){
                    distances1[1] = 2048;
                    distanceField2.setText("2048");
                }

            }
            else if (currentFilter == 2){
                distances2[1] = Integer.parseInt(this.distanceField2.getText());
                if (distances2[1] > 2048){
                    distances2[1] = 2048;
                    distanceField2.setText("2048");
                }
            }
            else if (currentFilter == 3){
                distances3[1] = Integer.parseInt(this.distanceField2.getText());
                if (distances3[1] > 2048){
                    distances3[1] = 2048;
                    distanceField2.setText("2048");
                }
            }
            else if (currentFilter == 4){
                distances4[1] = Integer.parseInt(this.distanceField2.getText());
                if (distances4[1] > 2048){
                    distances4[1] = 2048;
                    distanceField2.setText("2048");
                }
            }
            else if (currentFilter == 5){
                distances5[1] = Integer.parseInt(this.distanceField2.getText());
                if (distances5[1] > 2048){
                    distances5[1] = 2048;
                    distanceField2.setText("2048");
                }
            }
            else if (currentFilter == 6){
                distances6[1] = Integer.parseInt(this.distanceField2.getText());
                if (distances6[1] > 2048){
                    distances6[1] = 2048;
                    distanceField2.setText("2048");
                }
            }
            else if (currentFilter == 7){
                distances7[1] = Integer.parseInt(this.distanceField2.getText());
                if (distances7[1] > 2048){
                    distances7[1] = 2048;
                    distanceField2.setText("2048");
                }
            }
            else if (currentFilter == 8){
                distances8[1] = Integer.parseInt(this.distanceField2.getText());
                if (distances8[1] > 2048){
                    distances8[1] = 2048;
                    distanceField2.setText("2048");
                }
            }
        }

        if (!distanceField3.getText().isEmpty()){
            if (currentFilter == 1){
                distances1[2] = Integer.parseInt(this.distanceField3.getText());
                if (distances1[2] > 2048){
                    distances1[2] = 2048;
                    distanceField3.setText("2048");
                }

            }
            else if (currentFilter == 2){
                distances2[2] = Integer.parseInt(this.distanceField3.getText());
                if (distances2[2] > 2048){
                    distances2[2] = 2048;
                    distanceField3.setText("2048");
                }
            }
            else if (currentFilter == 3){
                distances3[2] = Integer.parseInt(this.distanceField3.getText());
                if (distances3[2] > 2048){
                    distances3[2] = 2048;
                    distanceField3.setText("2048");
                }
            }
            else if (currentFilter == 4){
                distances4[2] = Integer.parseInt(this.distanceField3.getText());
                if (distances4[2] > 2048){
                    distances4[2] = 2048;
                    distanceField3.setText("2048");
                }
            }
            else if (currentFilter == 5){
                distances5[2] = Integer.parseInt(this.distanceField3.getText());
                if (distances5[2] > 2048){
                    distances5[2] = 2048;
                    distanceField3.setText("2048");
                }
            }
            else if (currentFilter == 6){
                distances6[2] = Integer.parseInt(this.distanceField3.getText());
                if (distances6[2] > 2048){
                    distances6[2] = 2048;
                    distanceField3.setText("2048");
                }
            }
            else if (currentFilter == 7){
                distances7[2] = Integer.parseInt(this.distanceField3.getText());
                if (distances7[2] > 2048){
                    distances7[2] = 2048;
                    distanceField3.setText("2048");
                }
            }
            else if (currentFilter == 8){
                distances8[2] = Integer.parseInt(this.distanceField3.getText());
                if (distances8[2] > 2048){
                    distances8[2] = 2048;
                    distanceField3.setText("2048");
                }
            }
        }

//        if (currentFilter == 1){distanceField.setText(String.valueOf(distances1[0]));}
//        else if (currentFilter == 2){distanceField.setText(String.valueOf(distances2[0]));}
//        else if (currentFilter == 3){distanceField.setText(String.valueOf(distances3[0]));}
//        else if (currentFilter == 4){distanceField.setText(String.valueOf(distances4[0]));}
//        else if (currentFilter == 5){distanceField.setText(String.valueOf(distances5[0]));}
//        else if (currentFilter == 6){distanceField.setText(String.valueOf(distances6[0]));}
//        else if (currentFilter == 7){distanceField.setText(String.valueOf(distances7[0]));}
//        else if (currentFilter == 8){distanceField.setText(String.valueOf(distances8[0]));}

    }

    public void init(){
        this.client.keyboard.enableRepeatEvents(true);
        //super.init();
        //MatrixStack myMatrices = new MatrixStack();
        options1[0] = "Spawn";
        options2[0] = "Spawn";
        options3[0] = "Spawn";
        options4[0] = "Spawn";
        options5[0] = "Spawn";
        options6[0] = "Spawn";
        options7[0] = "Spawn";
        options8[0] = "Spawn";

        int x = width/2;
        int y = height/2;

        ButtonWidget addFilter = this.addButton(new ButtonWidget(10, 10, 70, 20, new LiteralText("Add Filter"), button -> {
            if(numFilters < 8){
                numFilters++;
            }
            else {
                System.out.println("Max filters reached");
            }
            System.out.println(numFilters);
        },
        (button, matrices, mouseX, mouseY) -> {
            if (numFilters == 8){
                this.renderTooltip(matrices, new LiteralText("Max filters reached"), mouseX, mouseY);
            }
        }
        ));

        ButtonWidget delete = this.addButton(new ButtonWidget(90, 10, 70, 20, new LiteralText("Delete Filter"), button -> {
            System.out.println("Delete filter pressed");
            if (numFilters == 1){
                System.out.println("Minimum filters reached");
            }
            else {
                numFilters--;
            }
        }));
        this.addButtons(filter1, filter2, filter3, filter4, filter5, filter6, filter7, filter8);

        ButtonWidget addStructure = this.addButton(new ButtonWidget(310, 10, 70, 20, new LiteralText("Add Structure"), button -> {
            if (currentFilter == 1){
                if (numStructuresArray[0] == 8){
                    System.out.print("Max sub-filters reached");
                }
                else {
                    numStructuresArray[0] = numStructuresArray[0] + 1;
                }

            }
            else if (currentFilter == 2){
                if (numStructuresArray[1] == 8){
                    System.out.print("Max sub-filters reached");
                }
                else {
                    numStructuresArray[1] = numStructuresArray[1] + 1;
                }
            }
            else if (currentFilter == 3){
                if (numStructuresArray[2] == 8){
                    System.out.print("Max sub-filters reached");
                }
                else {
                    numStructuresArray[2] = numStructuresArray[2] + 1;
                }
            }
            else if (currentFilter == 4){
                if (numStructuresArray[3] == 8){
                    System.out.print("Max sub-filters reached");
                }
                else {
                    numStructuresArray[3] = numStructuresArray[3] + 1;
                }
            }
            else if (currentFilter == 5){
                if (numStructuresArray[4] == 8){
                    System.out.print("Max sub-filters reached");
                }
                else {
                    numStructuresArray[4] = numStructuresArray[4] + 1;
                }
            }
            else if (currentFilter == 6){
                if (numStructuresArray[5] == 8){
                    System.out.print("Max sub-filters reached");
                }
                else {
                    numStructuresArray[5] = numStructuresArray[5] + 1;
                }
            }
            else if (currentFilter == 7){
                if (numStructuresArray[6] == 8){
                    System.out.print("Max sub-filters reached");
                }
                else {
                    numStructuresArray[6] = numStructuresArray[6] + 1;
                }
            }
            else if (currentFilter == 8){
                if (numStructuresArray[7] == 8){
                    System.out.print("Max sub-filters reached");
                }
                else {
                    numStructuresArray[7] = numStructuresArray[7] + 1;
                }
            }

        }));
        ButtonWidget deleteStructure = this.addButton(new ButtonWidget(400, 10, 70, 20, new LiteralText("Delete"), button -> {
            if (currentFilter == 1){
                if (numStructuresArray[0] == 1){
                    System.out.println("Min sub-filters reached");
                }
                else {
                    numStructuresArray[0] = numStructuresArray[0] - 1;
                }
            }
            else if (currentFilter == 2){
                if (numStructuresArray[1] == 1){
                    System.out.println("Min sub-filters reached");
                }
                else {
                    numStructuresArray[1] = numStructuresArray[1] - 1;
                }
            }
            else if (currentFilter == 3){
                if (numStructuresArray[2] == 1){
                    System.out.println("Min sub-filters reached");
                }
                else {
                    numStructuresArray[2] = numStructuresArray[2] - 1;
                }
            }
            else if (currentFilter == 4){
                if (numStructuresArray[3] == 1){
                    System.out.println("Min sub-filters reached");
                }
                else {
                    numStructuresArray[3] = numStructuresArray[3] - 1;
                }
            }
            else if (currentFilter == 5){
                if (numStructuresArray[4] == 1){
                    System.out.println("Min sub-filters reached");
                }
                else {
                    numStructuresArray[4] = numStructuresArray[4] - 1;
                }
            }
            else if (currentFilter == 6){
                if (numStructuresArray[5] == 1){
                    System.out.println("Min sub-filters reached");
                }
                else {
                    numStructuresArray[5] = numStructuresArray[5] - 1;
                }
            }
            else if (currentFilter == 7){
                if (numStructuresArray[6] == 1){
                    System.out.println("Min sub-filters reached");
                }
                else {
                    numStructuresArray[6] = numStructuresArray[6] - 1;
                }
            }
            else if (currentFilter == 8){
                if (numStructuresArray[7] == 1){
                    System.out.println("Min sub-filters reached");
                }
                else {
                    numStructuresArray[7] = numStructuresArray[7] - 1;
                }
            }
        }));


        ButtonWidget leftArrow1 = this.addButton(new ButtonWidget(143, 47, 15, 20, new LiteralText("<"), button -> {
            if (clickNum1 >= 1) {
                clickNum1 -= 1;
            }
            else {
                clickNum1 = 0;
            }

            if (currentFilter == 1){
                index1[0] = clickNum1;
                System.out.println(clickNum1);
            }
            else if (currentFilter == 2){
                index2[0] = clickNum1;
                System.out.println(clickNum1);
            }
            else if (currentFilter == 3){
                index3[0] = clickNum1;
                System.out.println(clickNum1);
            }
            else if (currentFilter == 4){
                index4[0] = clickNum1;
                System.out.println(clickNum1);
            }
            else if (currentFilter == 5){
                index5[0] = clickNum1;
                System.out.println(clickNum1);
            }
            else if (currentFilter == 6){
                index6[0] = clickNum1;
                System.out.println(clickNum1);
            }
            else if (currentFilter == 7){
                index7[0] = clickNum1;
                System.out.println(clickNum1);
            }
            else if (currentFilter == 8){
                index8[0] = clickNum1;
                System.out.println(clickNum1);
            }

        }));
        structure1 = this.addButton(new ButtonWidget(158, 47, 80, 20, new LiteralText(title1), button -> {
            System.out.println("pressed structure1 button");
        }));
        ButtonWidget rightArrow1 = this.addButton(new ButtonWidget(238, 47, 15, 20, new LiteralText(">"), button -> {
            if (clickNum1 < 15) {
                clickNum1 += 1;
            }
            else {
                clickNum1 = 15;
            }

            if (currentFilter == 1){
                index1[0] = clickNum1;
                System.out.println(clickNum1);
            }
            else if (currentFilter == 2){
                index2[0] = clickNum1;
                System.out.println(clickNum1);
            }
            else if (currentFilter == 3){
                index3[0] = clickNum1;
                System.out.println(clickNum1);
            }
            else if (currentFilter == 4){
                index4[0] = clickNum1;
                System.out.println(clickNum1);
            }
            else if (currentFilter == 5){
                index5[0] = clickNum1;
                System.out.println(clickNum1);
            }
            else if (currentFilter == 6){
                index6[0] = clickNum1;
                System.out.println(clickNum1);
            }
            else if (currentFilter == 7){
                index7[0] = clickNum1;
                System.out.println(clickNum1);
            }
            else if (currentFilter == 8){
                index8[0] = clickNum1;
                System.out.println(clickNum1);
            }
        }));
        this.distanceField = new TextFieldWidget(this.textRenderer, 262, 47, 32, 20, new LiteralText("Distance"));
        this.distanceField.setChangedListener(newText -> {
            if (newText.isEmpty()) {
                this.distanceField.setSuggestion("Dist.");
            } else {
                this.distanceField.setSuggestion(null);
            }
        });
        this.addChild(this.distanceField);
        leftStructure1 = this.addButton(new ButtonWidget(300, 47, 15, 20, new LiteralText("<"), button -> {
            if (!(fromClickNum1 == 0)) {
                fromClickNum1--;
            }
            if (fromClickNum1 == 1){
                fromClickNum1--;
            }
            System.out.println(fromClickNum1);


            if (currentFilter == 1) {
                fromIndex1[0] = fromClickNum1;
            }
            if (currentFilter == 2) {
                fromIndex2[0] = fromClickNum1;
            }
            if (currentFilter == 3) {
                fromIndex3[0] = fromClickNum1;
            }
            if (currentFilter == 4) {
                fromIndex4[0] = fromClickNum1;
            }
            if (currentFilter == 5) {
                fromIndex5[0] = fromClickNum1;
            }
            if (currentFilter == 6) {
                fromIndex6[0] = fromClickNum1;
            }
            if (currentFilter == 7) {
                fromIndex7[0] = fromClickNum1;
            }
            if (currentFilter == 8) {
                fromIndex8[0] = fromClickNum1;
            }


        }));
        structureDisplay1 = this.addButton(new ButtonWidget(315, 47, 80, 20, new LiteralText(fromTitle1), button -> {}));
        rightStructure1 = this.addButton(new ButtonWidget(396,47, 15, 20, new LiteralText(">"), button -> {
            if (currentFilter == 1) {
                if (!(fromClickNum1 == numStructuresArray[0])) {
                    fromClickNum1++;
                    if (fromClickNum1 == 1 && fromClickNum1 != numStructuresArray[0]){
                        fromClickNum1++;
                    }
                    else if (fromClickNum1 == 1){
                        fromClickNum1--;
                    }
                }
                System.out.println(fromClickNum1);
                fromIndex1[0] = fromClickNum1;
            }
            if (currentFilter == 2) {
                if (!(fromClickNum1 == numStructuresArray[1])) {
                    fromClickNum1++;
                    if (fromClickNum1 == 1 && fromClickNum1 != numStructuresArray[2]){
                        fromClickNum1++;
                    }
                    else if (fromClickNum1 == 1){
                        fromClickNum1--;
                    }
                }
                System.out.println(fromClickNum1);
                fromIndex2[0] = fromClickNum1;
            }
            if (currentFilter == 3) {
                if (!(fromClickNum1 == numStructuresArray[2])) {
                    fromClickNum1++;
                    if (fromClickNum1 == 1 && fromClickNum1 != numStructuresArray[2]){
                        fromClickNum1++;
                    }
                    else if (fromClickNum1 == 1){
                        fromClickNum1--;
                    }
                }
                System.out.println(fromClickNum1);
                fromIndex3[0] = fromClickNum1;
            }
            if (currentFilter == 4) {
                if (!(fromClickNum1 == numStructuresArray[3])) {
                    fromClickNum1++;
                    if (fromClickNum1 == 1 && fromClickNum1 != numStructuresArray[3]){
                        fromClickNum1++;
                    }
                    else if (fromClickNum1 == 1){
                        fromClickNum1--;
                    }
                }
                System.out.println(fromClickNum1);
                fromIndex4[0] = fromClickNum1;
            }
            if (currentFilter == 5) {
                if (!(fromClickNum1 == numStructuresArray[4])) {
                    fromClickNum1++;
                    if (fromClickNum1 == 1 && fromClickNum1 != numStructuresArray[4]){
                        fromClickNum1++;
                    }
                    else if (fromClickNum1 == 1){
                        fromClickNum1--;
                    }
                }
                System.out.println(fromClickNum1);
                fromIndex4[0] = fromClickNum1;
            }
            if (currentFilter == 6) {
                if (!(fromClickNum1 == numStructuresArray[5])) {
                    fromClickNum1++;
                    if (fromClickNum1 == 1 && fromClickNum1 != numStructuresArray[5]){
                        fromClickNum1++;
                    }
                    else if (fromClickNum1 == 1){
                        fromClickNum1--;
                    }
                }
                System.out.println(fromClickNum1);
                fromIndex5[0] = fromClickNum1;
            }
            if (currentFilter == 7) {
                if (!(fromClickNum1 == numStructuresArray[6])) {
                    fromClickNum1++;
                    if (fromClickNum1 == 1 && fromClickNum1 != numStructuresArray[6]){
                        fromClickNum1++;
                    }
                    else if (fromClickNum1 == 1){
                        fromClickNum1--;
                    }
                }
                System.out.println(fromClickNum1);
                fromIndex7[0] = fromClickNum1;
            }
            if (currentFilter == 8) {
                if (!(fromClickNum1 == numStructuresArray[7])) {
                    fromClickNum1++;
                    if (fromClickNum1 == 1 && fromClickNum1 != numStructuresArray[7]){
                        fromClickNum1++;
                    }
                    else if (fromClickNum1 == 1){
                        fromClickNum1--;
                    }
                }
                System.out.println(fromClickNum1);
                fromIndex8[0] = fromClickNum1;
            }

        }));




        leftArrow2 = this.addButton(new ButtonWidget(143, 70, 15, 20, new LiteralText("<"), button -> {
            if (clickNum2 >= 1) {
                clickNum2 -= 1;
            }
            else {
                clickNum2 = 0;
            }

            if (currentFilter == 1) {
                index1[1] = clickNum2;
            }
            else if (currentFilter == 2){
                index2[1] = clickNum2;
            }
            else if (currentFilter == 3){
                index2[1] = clickNum2;
            }
            else if (currentFilter == 4){
                index2[1] = clickNum2;
            }
            else if (currentFilter == 5){
                index2[1] = clickNum2;
            }
            else if (currentFilter == 6){
                index2[1] = clickNum2;
            }
            else if (currentFilter == 7){
                index2[1] = clickNum2;
            }
            else if (currentFilter == 8){
                index2[1] = clickNum2;
            }


        }));
        leftArrow2.active = false;
        leftArrow2.visible = false;
        structure2 = this.addButton(new ButtonWidget(158, 70, 80, 20, new LiteralText(title2), button -> {
            System.out.println("pressed structure2 button");
        }));
        structure2.active = false;
        structure2.visible = false;
        rightArrow2 = this.addButton(new ButtonWidget(238, 70, 15, 20, new LiteralText(">"), button -> {
            if (clickNum2 < 15) {
                clickNum2 += 1;
            }
            else {
                clickNum2 = 15;
            }
            if (currentFilter == 1) {
                index1[1] = clickNum2;
            }
            else if (currentFilter == 2){
                index2[1] = clickNum2;
            }
            else if (currentFilter == 3){
                index2[1] = clickNum2;
            }
            else if (currentFilter == 4){
                index2[1] = clickNum2;
            }
            else if (currentFilter == 5){
                index2[1] = clickNum2;
            }
            else if (currentFilter == 6){
                index2[1] = clickNum2;
            }
            else if (currentFilter == 7){
                index2[1] = clickNum2;
            }
            else if (currentFilter == 8){
                index2[1] = clickNum2;
            }
        }));
        rightArrow2.visible = false;
        rightArrow2.active = false;
        this.distanceField2 = new TextFieldWidget(this.textRenderer, 262, 70, 32, 20, new LiteralText("Distance"));
//        this.distanceField2.setChangedListener(newText -> {
//            if (newText.isEmpty()) {
//                this.distanceField2.setSuggestion("Dist.");
//            } else {
//                this.distanceField2.setSuggestion(null);
//            }
//        });
        this.addChild(this.distanceField2);
        this.distanceField2.visible = false;
        this.distanceField2.active = false;
        leftStructure2 = this.addButton(new ButtonWidget(300, 70, 15, 20, new LiteralText("<"), button -> {
            if (!(fromClickNum2 == 0)) {
                fromClickNum2--;
            }
            if (fromClickNum2 == 2){
                fromClickNum2--;
            }
            System.out.println(fromClickNum2);


            if (currentFilter == 1) {
                fromIndex1[1] = fromClickNum2;
            }
            if (currentFilter == 2) {
                fromIndex2[1] = fromClickNum2;
            }
            if (currentFilter == 3) {
                fromIndex3[1] = fromClickNum2;
            }
            if (currentFilter == 4) {
                fromIndex4[1] = fromClickNum2;
            }
            if (currentFilter == 5) {
                fromIndex5[1] = fromClickNum2;
            }
            if (currentFilter == 6) {
                fromIndex6[1] = fromClickNum2;
            }
            if (currentFilter == 7) {
                fromIndex7[1] = fromClickNum2;
            }
            if (currentFilter == 8) {
                fromIndex8[1] = fromClickNum2;
            }


        }));
        structureDisplay2 = this.addButton(new ButtonWidget(315, 70, 80, 20, new LiteralText(fromTitle2), button -> {}));
        rightStructure2 = this.addButton(new ButtonWidget(396,70, 15, 20, new LiteralText(">"), button -> {
            if (currentFilter == 1) {
                if (!(fromClickNum2 == numStructuresArray[0])) {
                    fromClickNum2++;
                    if (fromClickNum2 == 2 && fromClickNum2 != numStructuresArray[0]){
                        fromClickNum2++;
                    }
                    else if (fromClickNum2 == 2){
                        fromClickNum2--;
                    }
                }
                System.out.println(fromClickNum2);
                fromIndex1[1] = fromClickNum2;
            }
            if (currentFilter == 2) {
                if (!(fromClickNum2 == numStructuresArray[1])) {
                    fromClickNum2++;
                    if (fromClickNum2 == 2 && fromClickNum2 != numStructuresArray[2]){
                        fromClickNum2++;
                    }
                    else if (fromClickNum2 == 2){
                        fromClickNum2--;
                    }
                }
                System.out.println(fromClickNum2);
                fromIndex2[1] = fromClickNum2;
            }
            if (currentFilter == 3) {
                if (!(fromClickNum2 == numStructuresArray[2])) {
                    fromClickNum2++;
                    if (fromClickNum2 == 2 && fromClickNum2 != numStructuresArray[2]){
                        fromClickNum2++;
                    }
                    else if (fromClickNum2 == 2){
                        fromClickNum2--;
                    }
                }
                System.out.println(fromClickNum2);
                fromIndex3[1] = fromClickNum2;
            }
            if (currentFilter == 4) {
                if (!(fromClickNum2 == numStructuresArray[3])) {
                    fromClickNum2++;
                    if (fromClickNum2 == 2 && fromClickNum2 != numStructuresArray[3]){
                        fromClickNum2++;
                    }
                    else if (fromClickNum2 == 2){
                        fromClickNum2--;
                    }
                }
                System.out.println(fromClickNum2);
                fromIndex4[1] = fromClickNum2;
            }
            if (currentFilter == 5) {
                if (!(fromClickNum2 == numStructuresArray[4])) {
                    fromClickNum2++;
                    if (fromClickNum2 == 2 && fromClickNum2 != numStructuresArray[4]){
                        fromClickNum2++;
                    }
                    else if (fromClickNum2 == 2){
                        fromClickNum2--;
                    }
                }
                System.out.println(fromClickNum2);
                fromIndex4[1] = fromClickNum2;
            }
            if (currentFilter == 6) {
                if (!(fromClickNum2 == numStructuresArray[5])) {
                    fromClickNum2++;
                    if (fromClickNum2 == 2 && fromClickNum2 != numStructuresArray[5]){
                        fromClickNum2++;
                    }
                    else if (fromClickNum2 == 2){
                        fromClickNum2--;
                    }
                }
                System.out.println(fromClickNum2);
                fromIndex5[1] = fromClickNum2;
            }
            if (currentFilter == 7) {
                if (!(fromClickNum2 == numStructuresArray[6])) {
                    fromClickNum2++;
                    if (fromClickNum2 == 2 && fromClickNum2 != numStructuresArray[6]){
                        fromClickNum2++;
                    }
                    else if (fromClickNum2 == 2){
                        fromClickNum2--;
                    }
                }
                System.out.println(fromClickNum2);
                fromIndex7[1] = fromClickNum2;
            }
            if (currentFilter == 8) {
                if (!(fromClickNum2 == numStructuresArray[7])) {
                    fromClickNum2++;
                    if (fromClickNum2 == 2 && fromClickNum2 != numStructuresArray[7]){
                        fromClickNum2++;
                    }
                    else if (fromClickNum2 == 2){
                        fromClickNum2--;
                    }
                }
                System.out.println(fromClickNum2);
                fromIndex8[1] = fromClickNum2;
            }

        }));



        leftArrow3 = this.addButton(new ButtonWidget(143, 93, 15, 20, new LiteralText("<"), button -> {
            if (clickNum3 >= 1) {
                clickNum3 -= 1;
            }
            else {
                clickNum3 = 0;
            }

            if (currentFilter == 1) {
                index1[2] = clickNum3;
            }
            else if (currentFilter == 2){
                index2[2] = clickNum3;
            }
            else if (currentFilter == 3){
                index2[2] = clickNum3;
            }
            else if (currentFilter == 4){
                index2[2] = clickNum3;
            }
            else if (currentFilter == 5){
                index2[2] = clickNum3;
            }
            else if (currentFilter == 6){
                index2[2] = clickNum3;
            }
            else if (currentFilter == 7){
                index2[2] = clickNum3;
            }
            else if (currentFilter == 8){
                index2[2] = clickNum3;
            }


        }));
        leftArrow3.active = false;
        leftArrow3.visible = false;
        structure3 = this.addButton(new ButtonWidget(158, 93, 80, 20, new LiteralText(title2), button -> {
            System.out.println("pressed structure2 button");
        }));
        structure3.active = false;
        structure3.visible = false;
        rightArrow3 = this.addButton(new ButtonWidget(238, 93, 15, 20, new LiteralText(">"), button -> {
            if (clickNum3 < 15) {
                clickNum3 += 1;
            }
            else {
                clickNum3 = 15;
            }
            if (currentFilter == 1) {
                index1[2] = clickNum3;
            }
            else if (currentFilter == 2){
                index2[2] = clickNum3;
            }
            else if (currentFilter == 3){
                index2[2] = clickNum3;
            }
            else if (currentFilter == 4){
                index2[2] = clickNum3;
            }
            else if (currentFilter == 5){
                index2[2] = clickNum3;
            }
            else if (currentFilter == 6){
                index2[2] = clickNum3;
            }
            else if (currentFilter == 7){
                index2[2] = clickNum3;
            }
            else if (currentFilter == 8){
                index2[2] = clickNum3;
            }
        }));
        rightArrow3.visible = false;
        rightArrow3.active = false;
        this.distanceField3 = new TextFieldWidget(this.textRenderer, 262, 93, 32, 20, new LiteralText("Distance"));
        this.addChild(this.distanceField3);
        this.distanceField3.visible = false;
        this.distanceField3.active = false;
        leftStructure3 = this.addButton(new ButtonWidget(300, 93, 15, 20, new LiteralText("<"), button -> {
            if (!(fromClickNum2 == 0)) {
                fromClickNum2--;
            }
            if (fromClickNum2 == 2){
                fromClickNum2--;
            }
            System.out.println(fromClickNum2);


            if (currentFilter == 1) {
                fromIndex1[1] = fromClickNum2;
            }
            if (currentFilter == 2) {
                fromIndex2[1] = fromClickNum2;
            }
            if (currentFilter == 3) {
                fromIndex3[1] = fromClickNum2;
            }
            if (currentFilter == 4) {
                fromIndex4[1] = fromClickNum2;
            }
            if (currentFilter == 5) {
                fromIndex5[1] = fromClickNum2;
            }
            if (currentFilter == 6) {
                fromIndex6[1] = fromClickNum2;
            }
            if (currentFilter == 7) {
                fromIndex7[1] = fromClickNum2;
            }
            if (currentFilter == 8) {
                fromIndex8[1] = fromClickNum2;
            }


        }));
        structureDisplay3 = this.addButton(new ButtonWidget(315, 93, 80, 20, new LiteralText(fromTitle2), button -> {}));
        rightStructure3 = this.addButton(new ButtonWidget(396,93, 15, 20, new LiteralText(">"), button -> {
            if (currentFilter == 1) {
                if (!(fromClickNum2 == numStructuresArray[0])) {
                    fromClickNum2++;
                    if (fromClickNum2 == 2 && fromClickNum2 != numStructuresArray[0]){
                        fromClickNum2++;
                    }
                    else if (fromClickNum2 == 2){
                        fromClickNum2--;
                    }
                }
                System.out.println(fromClickNum2);
                fromIndex1[1] = fromClickNum2;
            }
            if (currentFilter == 2) {
                if (!(fromClickNum2 == numStructuresArray[1])) {
                    fromClickNum2++;
                    if (fromClickNum2 == 2 && fromClickNum2 != numStructuresArray[2]){
                        fromClickNum2++;
                    }
                    else if (fromClickNum2 == 2){
                        fromClickNum2--;
                    }
                }
                System.out.println(fromClickNum2);
                fromIndex2[1] = fromClickNum2;
            }
            if (currentFilter == 3) {
                if (!(fromClickNum2 == numStructuresArray[2])) {
                    fromClickNum2++;
                    if (fromClickNum2 == 2 && fromClickNum2 != numStructuresArray[2]){
                        fromClickNum2++;
                    }
                    else if (fromClickNum2 == 2){
                        fromClickNum2--;
                    }
                }
                System.out.println(fromClickNum2);
                fromIndex3[1] = fromClickNum2;
            }
            if (currentFilter == 4) {
                if (!(fromClickNum2 == numStructuresArray[3])) {
                    fromClickNum2++;
                    if (fromClickNum2 == 2 && fromClickNum2 != numStructuresArray[3]){
                        fromClickNum2++;
                    }
                    else if (fromClickNum2 == 2){
                        fromClickNum2--;
                    }
                }
                System.out.println(fromClickNum2);
                fromIndex4[1] = fromClickNum2;
            }
            if (currentFilter == 5) {
                if (!(fromClickNum2 == numStructuresArray[4])) {
                    fromClickNum2++;
                    if (fromClickNum2 == 2 && fromClickNum2 != numStructuresArray[4]){
                        fromClickNum2++;
                    }
                    else if (fromClickNum2 == 2){
                        fromClickNum2--;
                    }
                }
                System.out.println(fromClickNum2);
                fromIndex4[1] = fromClickNum2;
            }
            if (currentFilter == 6) {
                if (!(fromClickNum2 == numStructuresArray[5])) {
                    fromClickNum2++;
                    if (fromClickNum2 == 2 && fromClickNum2 != numStructuresArray[5]){
                        fromClickNum2++;
                    }
                    else if (fromClickNum2 == 2){
                        fromClickNum2--;
                    }
                }
                System.out.println(fromClickNum2);
                fromIndex5[1] = fromClickNum2;
            }
            if (currentFilter == 7) {
                if (!(fromClickNum2 == numStructuresArray[6])) {
                    fromClickNum2++;
                    if (fromClickNum2 == 2 && fromClickNum2 != numStructuresArray[6]){
                        fromClickNum2++;
                    }
                    else if (fromClickNum2 == 2){
                        fromClickNum2--;
                    }
                }
                System.out.println(fromClickNum2);
                fromIndex7[1] = fromClickNum2;
            }
            if (currentFilter == 8) {
                if (!(fromClickNum2 == numStructuresArray[7])) {
                    fromClickNum2++;
                    if (fromClickNum2 == 2 && fromClickNum2 != numStructuresArray[7]){
                        fromClickNum2++;
                    }
                    else if (fromClickNum2 == 2){
                        fromClickNum2--;
                    }
                }
                System.out.println(fromClickNum2);
                fromIndex8[1] = fromClickNum2;
            }

        }));

       //myMatrices.pop();

    }
    @Override
    public void tick() {
        super.tick();
        this.distanceField.tick();
        this.distanceField2.tick();
        this.distanceField3.tick();
    }

    @Override
    public void removed(){
        this.client.keyboard.enableRepeatEvents(false);
    }
    // I find myself wishing I could edit this to make it work
    public void end() { // Currently requires seedsearch (directory) in run directory (consider moving it to mods directory, perhaps defining an arg to set this too)
        ProcessBuilder pb = new ProcessBuilder("./seedsearch/seedsearch","-s","0","village:64+ruined_portal:64@village"); // use gson
        Process p;
        try {
            p = pb.start();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        OutputStream stream = p.getOutputStream();
        String string = stream.toString();
    }

    public void onClose(){
        assert this.client != null;
        end();
        if (this.parent != null){
            this.client.openScreen(this.parent);
        }
        else {
            this.client.openScreen(null);

        }
    }

    public void updateStructuresButtons(int index){
        if (numStructuresArray[index] >= 2){
            structure2.active = true;
            structure2.visible = true;
            leftArrow2.active = true;
            leftArrow2.visible = true;
            rightArrow2.active = true;
            rightArrow2.visible = true;
            distanceField2.visible = true;
            distanceField2.active = true;
            leftStructure2.active = true;
            leftStructure2.visible = true;
            rightStructure2.active = true;
            rightStructure2.visible = true;
            structureDisplay2.active = true;
            structureDisplay2.visible = true;

        }
        else {
            structure2.active = false;
            structure2.visible = false;
            leftArrow2.active = false;
            leftArrow2.visible = false;
            rightArrow2.active = false;
            rightArrow2.visible = false;
            distanceField2.visible = false;
            distanceField2.active = false;
            leftStructure2.active = false;
            leftStructure2.visible = false;
            rightStructure2.active = false;
            rightStructure2.visible = false;
            structureDisplay2.active = false;
            structureDisplay2.visible = false;
        }

        if (numStructuresArray[index] >= 3){
            structure3.active = true;
            structure3.visible = true;
            leftArrow3.active = true;
            leftArrow3.visible = true;
            rightArrow3.active = true;
            rightArrow3.visible = true;
            distanceField3.visible = true;
            distanceField3.active = true;
            leftStructure3.active = true;
            leftStructure3.visible = true;
            rightStructure3.active = true;
            rightStructure3.visible = true;
            structureDisplay3.active = true;
            structureDisplay3.visible = true;

        }
        else {
            structure3.active = false;
            structure3.visible = false;
            leftArrow3.active = false;
            leftArrow3.visible = false;
            rightArrow3.active = false;
            rightArrow3.visible = false;
            distanceField3.visible = false;
            distanceField3.active = false;
            leftStructure3.active = false;
            leftStructure3.visible = false;
            rightStructure3.active = false;
            rightStructure3.visible = false;
            structureDisplay3.active = false;
            structureDisplay3.visible = false;
        }
    }

    public void filterChange(){
        if (currentFilter == 1){
            updateStructuresButtons(0);
            distanceField.setText(String.valueOf(distances1[0]));
            distanceField2.setText(String.valueOf(distances1[1]));
            distanceField3.setText(String.valueOf(distances1[2]));
        }
        else if (currentFilter == 2){
            updateStructuresButtons(1);
            distanceField.setText(String.valueOf(distances2[0]));
            distanceField2.setText(String.valueOf(distances2[1]));
            distanceField3.setText(String.valueOf(distances2[2]));
        }
        else if (currentFilter == 3){
            updateStructuresButtons(2);
            distanceField.setText(String.valueOf(distances3[0]));
            distanceField2.setText(String.valueOf(distances3[1]));
            distanceField3.setText(String.valueOf(distances3[2]));
        }
        else if (currentFilter == 4){
            updateStructuresButtons(3);
            distanceField.setText(String.valueOf(distances4[0]));
            distanceField2.setText(String.valueOf(distances4[1]));
            distanceField3.setText(String.valueOf(distances4[2]));
        }
        else if (currentFilter == 5){
            updateStructuresButtons(4);
            distanceField.setText(String.valueOf(distances5[0]));
            distanceField2.setText(String.valueOf(distances5[1]));
            distanceField3.setText(String.valueOf(distances5[2]));
        }
        else if (currentFilter == 6){
            updateStructuresButtons(5);
            distanceField.setText(String.valueOf(distances6[0]));
            distanceField2.setText(String.valueOf(distances6[1]));
            distanceField3.setText(String.valueOf(distances6[2]));
        }
        else if (currentFilter == 7){
            updateStructuresButtons(6);
            distanceField.setText(String.valueOf(distances7[0]));
            distanceField2.setText(String.valueOf(distances7[1]));
            distanceField3.setText(String.valueOf(distances7[2]));
        }
        else if (currentFilter == 8){
            updateStructuresButtons(7);
            distanceField.setText(String.valueOf(distances8[0]));
            distanceField2.setText(String.valueOf(distances8[1]));
            distanceField3.setText(String.valueOf(distances8[2]));
        }
    }

    public void addButtons(ButtonWidget filter1, ButtonWidget filter2, ButtonWidget filter3, ButtonWidget filter4, ButtonWidget filter5, ButtonWidget filter6, ButtonWidget filter7, ButtonWidget filter8){
        this.addButton(filter1);
        filter1.visible = false;
        filter1.active = false;


        this.addButton(filter2);
        filter2.visible = false;
        filter2.active = false;

        this.addButton(filter3);
        filter3.visible = false;
        filter3.active = false;

        this.addButton(filter4);
        filter4.visible = false;
        filter4.active = false;

        this.addButton(filter5);
        filter5.visible = false;
        filter5.active = false;

        this.addButton(filter6);
        filter6.visible = false;
        filter6.active = false;

        this.addButton(filter7);
        filter7.visible = false;
        filter7.active = false;

        this.addButton(filter8);
        filter8.visible = false;
        filter8.active = false;
    }
}
