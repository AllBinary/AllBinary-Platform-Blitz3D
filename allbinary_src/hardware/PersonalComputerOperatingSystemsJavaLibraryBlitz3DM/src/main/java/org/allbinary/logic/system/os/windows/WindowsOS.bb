; jpackage org.allbinary.logic.system.os.windows
; jclass WindowsOS extends GenericOperatingSystem
Global WindowsOS__sinit% = 0
Function WindowsOS__clinit%()
    If (WindowsOS__sinit <> 0) Then
        Return 0
    EndIf
    WindowsOS__sinit = 1
    GenericOperatingSystem__clinit()
    Return 0
    Return 0
End Function
Function WindowsOS__initFields%(this%)
    Return 0
    Return 0
End Function
Function WindowsOS__init_0%(this%)
    GenericOperatingSystem__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    WindowsOS__initFields(this)
    WindowsOS__uset_scalable(this, 1)
    Return 0
    Return 0
End Function
Function WindowsOS__new_0%()
    Local this%
    WindowsOS__clinit()
    this = jnew(jcid_WindowsOS, jsize_WindowsOS)
    WindowsOS__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function WindowsOS__m_isAutoHide_0%(this%)
    Return 1
    Return 0
    Return 0
End Function

