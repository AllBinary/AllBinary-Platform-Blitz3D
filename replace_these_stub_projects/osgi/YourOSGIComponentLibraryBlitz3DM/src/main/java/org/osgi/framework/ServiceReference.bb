; jpackage org.osgi.framework
; jinterface ServiceReference extends Comparable
; jabstract ServiceReference getProperty_1
; jabstract ServiceReference getPropertyKeys_0
Global ServiceReference__sinit% = 0
Function ServiceReference__clinit%()
    If (ServiceReference__sinit <> 0) Then
        Return 0
    EndIf
    ServiceReference__sinit = 1
    Return 0
    Return 0
End Function

