#!/bin/bash

# Recursive Block Game Engine Build Script

echo "🏗️  Building Recursive Block Game Engine..."

# Clean previous builds
echo "🧹 Cleaning previous builds..."
rm -f *.class

# Compile all Java files (excluding MiniTester for now)
echo "🔨 Compiling Java files..."
javac Block.java BlockGame.java BlockToDraw.java GameColors.java Goal.java BlobGoal.java PerimeterGoal.java

if [ $? -eq 0 ]; then
    echo "✅ Compilation successful!"
    echo ""
    echo "🎮 To run the game:"
    echo "   java -cp . assignment3.BlockGame"
    echo ""
    echo "🧪 To run tests (requires JUnit):"
    echo "   # First download JUnit JARs, then:"
    echo "   javac -cp .:junit-jupiter-api-5.9.2.jar:junit-jupiter-engine-5.9.2.jar:opentest4j-1.2.0.jar *.java"
    echo ""
    echo "🚀 Ready to play!"
else
    echo "❌ Compilation failed!"
    exit 1
fi
