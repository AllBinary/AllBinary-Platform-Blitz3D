; jpackage org.osgi.framework
; jinterface ServiceRegistration
; jabstract ServiceRegistration getReference_0
Global ServiceRegistration__sinit% = 0
Function ServiceRegistration__clinit%()
    If (ServiceRegistration__sinit <> 0) Then
        Return 0
    EndIf
    ServiceRegistration__sinit = 1
    Return 0
    Return 0
End Function

