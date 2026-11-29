; jpackage org.osgi.framework
; jinterface BundleContext
; jabstract BundleContext getBundles_0
; jabstract BundleContext installBundle_1
; jabstract BundleContext registerService_3
; jabstract BundleContext getService_1
; jabstract BundleContext getServiceReferences_2
; jabstract BundleContext getServiceReference_1
Global BundleContext__sinit% = 0
Function BundleContext__clinit%()
    If (BundleContext__sinit <> 0) Then
        Return 0
    EndIf
    BundleContext__sinit = 1
    Return 0
    Return 0
End Function

