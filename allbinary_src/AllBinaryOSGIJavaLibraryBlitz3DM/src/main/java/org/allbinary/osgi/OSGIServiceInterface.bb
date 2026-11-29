; jpackage org.allbinary.osgi
; jinterface OSGIServiceInterface
Global OSGIServiceInterface__sinit% = 0
Function OSGIServiceInterface__clinit%()
    If (OSGIServiceInterface__sinit <> 0) Then
        Return 0
    EndIf
    OSGIServiceInterface__sinit = 1
    Return 0
    Return 0
End Function

