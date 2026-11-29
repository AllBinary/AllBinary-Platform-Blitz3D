; jpackage org.osgi.framework
; jinterface BundleActivator
Global BundleActivator__sinit% = 0
Function BundleActivator__clinit%()
    If (BundleActivator__sinit <> 0) Then
        Return 0
    EndIf
    BundleActivator__sinit = 1
    Return 0
    Return 0
End Function

