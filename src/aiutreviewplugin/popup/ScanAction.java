
package aiutreviewplugin.popup;

import org.eclipse.core.resources.IFile;
import org.eclipse.jface.action.IAction;
import org.eclipse.jface.dialogs.MessageDialog;
import org.eclipse.jface.viewers.ISelection;
import org.eclipse.jface.viewers.IStructuredSelection;
import org.eclipse.ui.IObjectActionDelegate;
import org.eclipse.ui.IWorkbenchPart;
import java.io.*;
import java.nio.charset.StandardCharsets;
import java.util.stream.Collectors;

public class ScanAction implements IObjectActionDelegate {
    private IFile selectedFile;

    @Override
    public void run(IAction action) {
        if (selectedFile != null) {
            String markdown = readMarkdown();
            MessageDialog.openInformation(null, "AI UT Review", markdown);
        }
    }

    private String readMarkdown() {
        try (InputStream is = getClass().getResourceAsStream("/resources/aiutreviewplugin/ai-review-standard.md")) {
            if (is == null) return "Standard file not found.";
            return new BufferedReader(new InputStreamReader(is, StandardCharsets.UTF_8))
                    .lines().collect(Collectors.joining("\n"));
        } catch (Exception e) {
            return "Error reading standard: " + e.getMessage();
        }
    }

    @Override
    public void selectionChanged(IAction action, ISelection selection) {
        if (selection instanceof IStructuredSelection) {
            Object element = ((IStructuredSelection) selection).getFirstElement();
            if (element instanceof IFile) {
                selectedFile = (IFile) element;
            }
        }
    }

    @Override
    public void setActivePart(IAction action, IWorkbenchPart targetPart) {}
}
