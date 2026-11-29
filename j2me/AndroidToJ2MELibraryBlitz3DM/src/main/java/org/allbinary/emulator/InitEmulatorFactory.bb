; jpackage org.allbinary.emulator
; jclass InitEmulatorFactory extends Object
; jfield InitEmulatorFactory initEmulator
Global InitEmulatorFactory__sinit% = 0
Global InitEmulatorFactory__sv_instance% = 0
Function InitEmulatorFactory__sget_instance%()
    InitEmulatorFactory__clinit()
    Return InitEmulatorFactory__sv_instance
    Return 0
End Function
Function InitEmulatorFactory__sset_instance%(v%)
    InitEmulatorFactory__clinit()
    InitEmulatorFactory__sv_instance = v
    Return v
    Return 0
End Function
Function InitEmulatorFactory__clinit%()
    If (InitEmulatorFactory__sinit <> 0) Then
        Return 0
    EndIf
    InitEmulatorFactory__sinit = 1
    Object__clinit()
    InitEmulatorFactory__sv_instance = InitEmulatorFactory__new_0()
    Return 0
    Return 0
End Function
Function InitEmulatorFactory__initFields%(this%)
    InitEmulatorFactory__uset_initEmulator(this, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function InitEmulatorFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return InitEmulatorFactory__initFields(this)
    Return 0
End Function
Function InitEmulatorFactory__new_0%()
    Local this%
    InitEmulatorFactory__clinit()
    this = jnew(jcid_InitEmulatorFactory, jsize_InitEmulatorFactory)
    InitEmulatorFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function InitEmulatorFactory__s_getInstance_0%()
    InitEmulatorFactory__clinit()
    Return InitEmulatorFactory__sget_instance()
    Return 0
    Return 0
End Function
Function InitEmulatorFactory__m_setInitEmulator_1__pZ%(this%, p_initEmulator%)
    Local l_initEmulator%
    l_initEmulator = p_initEmulator
    InitEmulatorFactory__uset_initEmulator(this, l_initEmulator)
    Return 0
    Return 0
End Function
Function InitEmulatorFactory__m_isInitEmulator_0%(this%)
    Return InitEmulatorFactory__uget_initEmulator(this)
    Return 0
    Return 0
End Function

