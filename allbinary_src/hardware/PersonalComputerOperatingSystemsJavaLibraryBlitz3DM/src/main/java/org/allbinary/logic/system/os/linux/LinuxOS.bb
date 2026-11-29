; jpackage org.allbinary.logic.system.os.linux
; jclass LinuxOS extends GenericOperatingSystem
Global LinuxOS__sinit% = 0
Function LinuxOS__clinit%()
    If (LinuxOS__sinit <> 0) Then
        Return 0
    EndIf
    LinuxOS__sinit = 1
    GenericOperatingSystem__clinit()
    Return 0
    Return 0
End Function
Function LinuxOS__initFields%(this%)
    Return 0
    Return 0
End Function
Function LinuxOS__init_0%(this%)
    GenericOperatingSystem__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    LinuxOS__initFields(this)
    LinuxOS__uset_scalable(this, 1)
    Return 0
    Return 0
End Function
Function LinuxOS__new_0%()
    Local this%
    LinuxOS__clinit()
    this = jnew(jcid_LinuxOS, jsize_LinuxOS)
    LinuxOS__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function LinuxOS__m_isAutoHide_0%(this%)
    Return 1
    Return 0
    Return 0
End Function

