package com.researchersajid.sydra.language;

import com.intellij.execution.configurations.GeneralCommandLine;
import com.intellij.execution.executors.DefaultRunExecutor;
import com.intellij.execution.process.OSProcessHandler;
import com.intellij.execution.ui.ConsoleView;
import com.intellij.execution.ui.RunContentDescriptor;
import com.intellij.execution.ui.RunContentManager;
import com.intellij.execution.filters.TextConsoleBuilderFactory;
import com.intellij.notification.NotificationGroupManager;
import com.intellij.notification.NotificationType;
import com.intellij.openapi.actionSystem.*;
import com.intellij.openapi.fileEditor.FileDocumentManager;
import com.intellij.openapi.project.Project;
import com.intellij.openapi.vfs.VirtualFile;
import org.jetbrains.annotations.NotNull;
public class RunSydraAction extends AnAction {
    protected String[] extraArgs(){return new String[0];}
    protected String titlePrefix(){return "Sydra: ";}
    @Override public void actionPerformed(@NotNull AnActionEvent e){
        Project project=e.getProject(); VirtualFile file=e.getData(CommonDataKeys.VIRTUAL_FILE);
        if(project==null||file==null)return;
        FileDocumentManager.getInstance().saveAllDocuments();
        String exe=SydraSettings.getInstance().getState().executablePath;
        if(exe==null||exe.isBlank())exe="sydra";
        try{
            java.util.List<String> argv=new java.util.ArrayList<>();argv.add(exe);argv.addAll(java.util.List.of(extraArgs()));argv.add(file.getPath());
            GeneralCommandLine cmd=new GeneralCommandLine(argv);
            if(file.getParent()!=null)cmd.setWorkDirectory(file.getParent().getPath());
            OSProcessHandler handler=new OSProcessHandler(cmd);
            ConsoleView console=TextConsoleBuilderFactory.getInstance().createBuilder(project).getConsole();
            console.attachToProcess(handler);
            RunContentDescriptor d=new RunContentDescriptor(console,handler,console.getComponent(),titlePrefix()+file.getName());
            RunContentManager.getInstance(project).showRunContent(DefaultRunExecutor.getRunExecutorInstance(),d);
            handler.startNotify();
        }catch(Exception ex){
            NotificationGroupManager.getInstance().getNotificationGroup("Sydra")
                .createNotification("Could not run Sydra","Check the Sydra executable path in Settings | Sydra. "+ex.getMessage(),NotificationType.ERROR)
                .notify(project);
        }
    }
    @Override public void update(@NotNull AnActionEvent e){
        VirtualFile f=e.getData(CommonDataKeys.VIRTUAL_FILE);
        e.getPresentation().setEnabledAndVisible(f!=null&&"syd".equalsIgnoreCase(f.getExtension()));
    }
    @Override public @NotNull ActionUpdateThread getActionUpdateThread(){return ActionUpdateThread.BGT;}
}
