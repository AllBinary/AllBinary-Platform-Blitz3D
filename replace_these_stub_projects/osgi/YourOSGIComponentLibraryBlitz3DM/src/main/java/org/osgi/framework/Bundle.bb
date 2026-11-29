; jpackage org.osgi.framework
; jinterface Bundle
; jabstract Bundle getSymbolicName_0
; jabstract Bundle start_0
; jabstract Bundle start_1
Global Bundle__sinit% = 0
Function Bundle__clinit%()
    If (Bundle__sinit <> 0) Then
        Return 0
    EndIf
    Bundle__sinit = 1
    Return 0
    Return 0
End Function

