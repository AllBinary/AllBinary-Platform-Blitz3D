; jpackage org.allbinary.logic.system.os
; jclass SystemProperties extends Object
; jfield SystemProperties OS_NAME OS_ARCH OS_VERSION USER_HOME
Global SystemProperties__sinit% = 0
Global SystemProperties__sv_instance% = 0
Function SystemProperties__sget_instance%()
    SystemProperties__clinit()
    Return SystemProperties__sv_instance
    Return 0
End Function
Function SystemProperties__sset_instance%(v%)
    SystemProperties__clinit()
    SystemProperties__sv_instance = v
    Return v
    Return 0
End Function
Function SystemProperties__clinit%()
    If (SystemProperties__sinit <> 0) Then
        Return 0
    EndIf
    SystemProperties__sinit = 1
    Object__clinit()
    SystemProperties__sv_instance = SystemProperties__new_0()
    Return 0
    Return 0
End Function
Function SystemProperties__initFields%(this%)
    SystemProperties__uset_OS_NAME(this, jr_str(jls_bff5230db10417d4))
    If (jexc <> 0) Then
        Return 0
    EndIf
    SystemProperties__uset_OS_ARCH(this, jr_str(jls_e4d27e8cc89c3d4c))
    If (jexc <> 0) Then
        Return 0
    EndIf
    SystemProperties__uset_OS_VERSION(this, jr_str(jls_e8ae3bd51b2af652))
    If (jexc <> 0) Then
        Return 0
    EndIf
    SystemProperties__uset_USER_HOME(this, jr_str(jls_0b46720a14b051e3))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function SystemProperties__s_getInstance_0%()
    SystemProperties__clinit()
    Return SystemProperties__sget_instance()
    Return 0
    Return 0
End Function
Function SystemProperties__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    SystemProperties__initFields(this)
    Return 0
    Return 0
End Function
Function SystemProperties__new_0%()
    Local this%
    SystemProperties__clinit()
    this = jnew(jcid_SystemProperties, jsize_SystemProperties)
    SystemProperties__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function SystemProperties__m_getName_0%(this%)
    Return System__s_getProperty_1__hS(SystemProperties__uget_OS_NAME(this))
    Return 0
    Return 0
End Function
Function SystemProperties__m_getArch_0%(this%)
    Return System__s_getProperty_1__hS(SystemProperties__uget_OS_ARCH(this))
    Return 0
    Return 0
End Function
Function SystemProperties__m_getVersion_0%(this%)
    Return System__s_getProperty_1__hS(SystemProperties__uget_OS_VERSION(this))
    Return 0
    Return 0
End Function
Function SystemProperties__m_getUserHomePath_0%(this%)
    Return System__s_getProperty_1__hS(SystemProperties__uget_USER_HOME(this))
    Return 0
    Return 0
End Function
; jstr jls_0b46720a14b051e3 "user.home"
; jstr jls_bff5230db10417d4 "os.name"
; jstr jls_e4d27e8cc89c3d4c "os.arch"
; jstr jls_e8ae3bd51b2af652 "os.version"

