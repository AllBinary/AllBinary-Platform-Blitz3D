; jpackage org.allbinary.input.automation
; jinterface RemoteFramework
; jabstract RemoteFramework connect_1
; jabstract RemoteFramework disconnect_1
; jabstract RemoteFramework getSystemProperties_1
Global RemoteFramework__sinit% = 0
Function RemoteFramework__clinit%()
    If (RemoteFramework__sinit <> 0) Then
        Return 0
    EndIf
    RemoteFramework__sinit = 1
    Return 0
    Return 0
End Function

