/*
 *
 *  * zpm2mod-legacy
 *  * Copyright (C) 2026 gltexture
 *  *
 *  * This program is free software: you can redistribute it and/or modify
 *  * it under the terms of the GNU General Public License as published by
 *  * the Free Software Foundation, either version 3 of the License, or
 *  * (at your option) any later version.
 *  *
 *  * This program is distributed in the hope that it will be useful,
 *  * but WITHOUT ANY WARRANTY; without even the implied warranty of
 *  * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE. See the
 *  * GNU General Public License for more details.
 *  *
 *  * You should have received a copy of the GNU General Public License
 *  * along with this program. If not, see <https://www.gnu.org/licenses/>.
 *
 */

package ru.hook.disk;

import org.apache.commons.io.FileUtils;
import org.apache.commons.io.IOUtils;
import ru.hook.asm.HookClassTransformer;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class DiskHookLib {

    File untransformedDir = new File("untransformed");
    File transformedDir = new File("transformed");
    File hooksDir = new File("hooks");

    public static void main(String[] args) throws IOException {
        new DiskHookLib().process();
    }

    private static List<File> getFiles(String postfix, File dir) throws IOException {
        ArrayList<File> files = new ArrayList<File>();
        File[] filesArray = dir.listFiles();
        if (filesArray != null) {
            for (File file : dir.listFiles()) {
                if (file.isDirectory()) {
                    files.addAll(getFiles(postfix, file));
                } else if (file.getName().toLowerCase().endsWith(postfix)) {
                    files.add(file);
                }
            }
        }
        return files;
    }

    void process() throws IOException {
        HookClassTransformer transformer = new HookClassTransformer();
        for (File file : getFiles(".class", hooksDir)) {
            transformer.registerHookContainer(FileUtils.readFileToByteArray(file));
            // теперь file надо скопировать в transformedDir, сохранив путь
        }
        for (File file : getFiles(".class", untransformedDir)) {
            byte[] bytes = IOUtils.toByteArray(new FileInputStream(file));
            String className = ""; //нужно из пути получить название класса через точки вроде ru.lol.DatClass
            byte[] newBytes = transformer.transform(className, bytes);
            // надо закинуть файл, состоящий из newBytes в transformedDir, сохранив путь
        }
    }


}
