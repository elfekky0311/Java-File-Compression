/**
* FileCompress.java
*
* The FileCompress class represents the logic used to compress a file using a 
* dictionary-based approach, similar to the LZW compression algorithm. It works 
* in conjunction with the HashDictionary and Record classes to store and reference 
* string patterns from the input file. This class builds a dictionary of substrings 
* and writes the corresponding codes to a compressed output file.
*
* Author: Omar Elfekky
* Date: June 27th 2025
*/

public class FileCompress {
    private HashDictionary hashTable;
    //initializes a new hash table with a prime size for better distribution
    public FileCompress() {
        //prime number between 4000-10000
        int tableSize = 4093;
        this.hashTable = new HashDictionary(tableSize);
    }
    //main compression method that takes inputted file and returns a compressed file
    public CompressedFile compressor(String fileName) {
        try {
            //create output file writer and input file reader
            CompressedFile outputFile = new CompressedFile(fileName);
            MyReader inputFile = new MyReader(fileName);

            //initialize dictionary with all the possible single-character strings
            for (int i = 0; i < 256; i++) {
                String key = String.valueOf((char) i);
                hashTable.put(new Record(key, i));
            }
            //next available code 
            int nextCode = 256;
            //tracks the current substring bring built
            StringBuilder currentStr = new StringBuilder();
            int byteRead;
            //read input file one byte at a time
            while ((byteRead = inputFile.read()) != -1) {
                char c = (char) byteRead;
                //add a character to the substring
                currentStr.append(c); 
                //if the extended string is not in the dictionary
                if (hashTable.get(currentStr.toString()) == null) {
                    //get the longest known prefix
                    String knownPrefix = currentStr.substring(0, currentStr.length() - 1);
                    Record record = hashTable.get(knownPrefix);
                    //check if the prefix should exist in the dictionary
                    if (record == null) {
                        throw new RuntimeException("Compression error, no prefix found!! :(");
                    }
                    //output the code for the known prefix
                    outputFile.output(record.getData());
                    //ddd new entry to dictionary if within size limit 
                    if (hashTable.numRecords() < 4096) {
                        hashTable.put(new Record(currentStr.toString(), nextCode++));
                    }
                    //reset current string to just the new character
                    currentStr = new StringBuilder(String.valueOf(c));
                }
            }
            //output code for any remaining substring
            if (currentStr.length() > 0) {
                Record record = hashTable.get(currentStr.toString());
                outputFile.output(record.getData());
            }
            //finalize and close
            inputFile.close();
            outputFile.flush();
            outputFile.close();
            return outputFile;
        } catch (Exception e) {
            throw new RuntimeException("Compression failed!!", e);
        }
    }
}
