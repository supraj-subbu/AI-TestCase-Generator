package com.supraj.ai.parser;

import java.util.List;

import com.supraj.ai.dto.Content;
import com.supraj.ai.dto.Description;

public class ADFParser {

    public static String parse(Description description) {

        if (description == null) {
            return "";
        }

        StringBuilder builder = new StringBuilder();

        parseContents(description.getContent(), builder);

        return builder.toString().trim();
    }

    private static void parseContents(List<Content> contents,
                                      StringBuilder builder) {

        if (contents == null) {
            return;
        }

        for (Content node : contents) {

            if (node == null) {
                continue;
            }

            switch (node.getType()) {

                case "paragraph":

                    parseContents(node.getContent(), builder);
                    builder.append("\n\n");
                    break;

                case "text":

                    builder.append(node.getText());
                    break;

                case "hardBreak":

                    builder.append("\n");
                    break;

                case "codeBlock":

                    parseContents(node.getContent(), builder);
                    builder.append("\n\n");
                    break;

                default:

                    parseContents(node.getContent(), builder);
            }
        }
    }
}