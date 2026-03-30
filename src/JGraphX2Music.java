import com.mxgraph.layout.hierarchical.mxHierarchicalLayout;
import com.mxgraph.swing.mxGraphComponent;
import com.mxgraph.util.mxPoint;
import com.mxgraph.view.mxGraph;

import javax.swing.*;
import java.util.Arrays;

public class JGraphX2Music extends JFrame
{
    private static final long serialVersionUID = -2707712944901661771L;
    SimpleTreeNode<String> root = createSimpleTreeNode();
    public void fillGraphFromModel( mxGraph graph) {
// graphUpdate
        Object parent = graph.getDefaultParent();
        graph.getModel().beginUpdate();
        try
        {
            Object vRoot = graph.insertVertex(parent, null,
                    createSimpleTreeNode().getData(), 80, 00, 110, 70, getCustomStyleRed());
            CreateGraphPoints(graph, parent, vRoot, createSimpleTreeNode());
            setPinkTheme(graph);
            mxHierarchicalLayout layout = new mxHierarchicalLayout(graph);
            layout.setUseBoundingBox(false);
            layout.execute(parent);
        }
        finally
        {
            graph.getModel().endUpdate();
        }
        mxGraphComponent graphComponent = new mxGraphComponent(graph);
    }

    private String getCustomStyle()
    {
        return "rounded=true;fontColor=red;fillColor=lightblue;";
    }

    private String getCustomStyleRed()
    {
        return "rounded=true;fontColor=red;fillColor=yellow;";
    }


    public void CreateGraphPoints(mxGraph graph, Object parent, Object vRoot,
                                  SimpleTreeNode<String> parentNode)
    {
        for(SimpleTreeNode child : parentNode.getChildren())
        {
            Object meRoot = graph.insertVertex(parent, null, child.getData(), 80,
                    0, 110, 70, getCustomStyle());
     //        0, 110, 70, "rounded=true;fontColor=red;fillColor=lightblue;");
            graph.insertEdge(parent, null, "", vRoot, meRoot);
            if(child.childCount() > 0)
            {
// Recursively draw nodes
                CreateGraphPoints(graph, parent, meRoot, child);
            }
        }
    }
    public JGraphX2Music()
    {
        super("Music Tree");
        mxGraph graph = new mxGraph();
        fillGraphFromModel(graph);
        mxGraphComponent graphComponent = new mxGraphComponent(graph);
        graph.getView().setTranslate(new mxPoint(50,30));
        getContentPane().add(graphComponent);
    }
    public SimpleTreeNode<String> createSimpleTreeNode() {
        root = new SimpleTreeNode<>("Music");
        SimpleTreeNode<String> musicTheory = new SimpleTreeNode<>("Music theory");
        SimpleTreeNode<String> musicPlatforms = new SimpleTreeNode<>("Music platforms");
        SimpleTreeNode<String> musicInstruments = new SimpleTreeNode<>("Musical \ninstruments");
        SimpleTreeNode<String> musicProduction =   new SimpleTreeNode<>("Music \nProduction");
        SimpleTreeNode<String> studioOne =   new SimpleTreeNode<>("Studio One");
        SimpleTreeNode<String> proTools =   new SimpleTreeNode<>("Pro Tools");
        SimpleTreeNode<String> flStudio =   new SimpleTreeNode<>("FL Studio");
        musicInstruments.addChildren(Arrays.asList(
                new SimpleTreeNode<>("piano"),
                new SimpleTreeNode<>("flute"),
                new SimpleTreeNode<>("trumpet"),
                new SimpleTreeNode<>("harp")));


      SimpleTreeNode<String> chords = new SimpleTreeNode<>("Chords");

        SimpleTreeNode<String> cmajor  = new SimpleTreeNode<>("C major");
        SimpleTreeNode<String> gmajor  = new SimpleTreeNode<>("G major");
        SimpleTreeNode<String> fmajor  = new SimpleTreeNode<>("F major");
        SimpleTreeNode<String> dminor  = new SimpleTreeNode<>("D minor");
        SimpleTreeNode<String> fssharpmajor  = new SimpleTreeNode<>("F# major");
        SimpleTreeNode<String> bminor  = new SimpleTreeNode<>("B minor");
        chords.addChildren(Arrays.asList(dminor, gmajor,fssharpmajor, bminor));
        SimpleTreeNode<String> scales  = new SimpleTreeNode<>("Scales");
        scales.addChildren(Arrays.asList(cmajor,fmajor, gmajor));
        SimpleTreeNode<String> counterpoint  = new SimpleTreeNode<>("Counterpoint");
        musicTheory.addChildren(Arrays.asList(chords, scales,counterpoint));
        musicPlatforms.addChild("Spotify");
        musicPlatforms.addChild("Apple music");
        musicProduction.addChildren(Arrays.asList(flStudio, proTools, studioOne));

        root.addChildren(Arrays.asList(musicTheory, musicPlatforms, musicInstruments,musicProduction));

        for (SimpleTreeNode child: root.getChildren()) {
            root.printChildren(child);
        }
        return root;
    }

    private static void setPinkTheme(mxGraph graph) {
// Default vertex (node) style
        var style = graph.getStylesheet().getDefaultVertexStyle();
        style.put("fillColor", "#FFC0CB"); // Light pink fill
        style.put("strokeColor", "#FF69B4"); // Dark pink border
        style.put("fontColor", "#D70065"); // Vivid pink text
        style.put("fontStyle", 1); // Bold font
        style.put("verticalAlign", "middle");
        style.put("horizontalAlign", "center");
        style.put("shape", "ellipse"); // Circular nodes
        style.put("fontSize", 14); // Slightly larger font size
        style.put("whiteSpace", "wrap"); // Wrap text inside the node
    }

    public static void main(String[] args)
    {
        JGraphX2Music frame = new JGraphX2Music();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(1740, 600);
        frame.setVisible(true);
    }
}
