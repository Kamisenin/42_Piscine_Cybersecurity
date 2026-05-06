package fr.forty_two.csenelle.ex01;
import picocli.CommandLine;
import picocli.CommandLine.*;

@Command(name = "spider", mixinStandardHelpOptions = true)
public class Main implements Runnable {

    @Parameters(index = "0", description = "targeted URL")
    private String url;

    @Option(names = {"-r", "-recursive"}, description = "recursively downloads the images in a URL received as a parameter")
    private boolean recursive;

    @Option(names = {"-l", "-length"}, description = "indicates the maximum depth level of the recursive download. " +
            "If not indicated, it will be 5", defaultValue = "-1")
    private int depth_length;

    @Option(names = {"-p", "-path"}, description = "indicates the path where the downloaded files will be saved." +
            "If not specified, ./data/ will be used", defaultValue = "./data/")
    private String path;

    public void run() {
        if (!recursive && depth_length > -1)
            throw new ParameterException(new CommandLine(this), "-length needs -r to be specified");
        else if (recursive && depth_length < 0)
            depth_length = 5;
//        System.out.println("url :" + url + "\nrecursive : " + recursive
//                + "\ndepth_length : " + depth_length + "\npath :" + path);
        try {
            Spider spider = new Spider(url, path, recursive, depth_length);
            ;
        } catch (RuntimeException e) {
            throw new ParameterException(new CommandLine(this), e.getMessage());
        }
    }

    public static void main(String[] args) {

        new CommandLine(new Main()).setExecutionExceptionHandler((ex, cmd, parseResult) -> {
            cmd.getErr().println(cmd.getColorScheme().errorText(ex.getMessage()));
            return 1;
        }).execute(args);
    }
}
