#!/bin/bash

# Recursive Block Game Engine Run Script

echo "🎮 Starting Recursive Block Game Engine..."

# Check if the game is compiled
if [ ! -f "BlockGame.class" ]; then
    echo "⚠️  Game not compiled yet. Building first..."
    ./build.sh
fi

# Run the game with proper package name
echo "🚀 Launching game..."
java -cp . assignment3.BlockGame
