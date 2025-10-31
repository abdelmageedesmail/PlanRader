# APPROACH 1: Using CMAKE_SHARED_LINKER_FLAGS (Global approach)
cmake_minimum_required(VERSION 3.4.1)
project("PlanRadar")
add_library(native-lib SHARED native-lib.cpp)

find_library(log-lib log)
target_link_libraries(native-lib ${log-lib})

