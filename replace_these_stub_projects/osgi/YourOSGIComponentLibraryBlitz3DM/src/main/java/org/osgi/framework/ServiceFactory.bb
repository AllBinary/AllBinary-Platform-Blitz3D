; jpackage org.osgi.framework
; jinterface ServiceFactory
Global ServiceFactory__sinit% = 0
Function ServiceFactory__clinit%()
    If (ServiceFactory__sinit <> 0) Then
        Return 0
    EndIf
    ServiceFactory__sinit = 1
    Return 0
    Return 0
End Function

