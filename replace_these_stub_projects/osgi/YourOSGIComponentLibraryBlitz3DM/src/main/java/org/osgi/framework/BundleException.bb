; jpackage org.osgi.framework
; jclass BundleException extends Exception
Global BundleException__sinit% = 0
Function BundleException__clinit%()
    If (BundleException__sinit <> 0) Then
        Return 0
    EndIf
    BundleException__sinit = 1
    Exception__clinit()
    Return 0
    Return 0
End Function
Function BundleException__initFields%(this%)
    Return 0
    Return 0
End Function
Function BundleException__init_0%(this%)
    Exception__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return BundleException__initFields(this)
    Return 0
End Function
Function BundleException__new_0%()
    Local this%
    BundleException__clinit()
    this = jnew(jcid_BundleException, jsize_BundleException)
    BundleException__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function

