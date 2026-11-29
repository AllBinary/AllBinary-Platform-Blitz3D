; jpackage org.allbinary.game.input
; jclass KeyFactoryInitializer extends Init
; jfield KeyFactoryInitializer logUtil
Global KeyFactoryInitializer__sinit% = 0
Function KeyFactoryInitializer__clinit%()
    If (KeyFactoryInitializer__sinit <> 0) Then
        Return 0
    EndIf
    KeyFactoryInitializer__sinit = 1
    Init__clinit()
    Return 0
    Return 0
End Function
Function KeyFactoryInitializer__initFields%(this%)
    KeyFactoryInitializer__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function KeyFactoryInitializer__init_0%(this%)
    Init__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return KeyFactoryInitializer__initFields(this)
    Return 0
End Function
Function KeyFactoryInitializer__new_0%()
    Local this%
    KeyFactoryInitializer__clinit()
    this = jnew(jcid_KeyFactoryInitializer, jsize_KeyFactoryInitializer)
    KeyFactoryInitializer__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function KeyFactoryInitializer__m_init_0%(this%)
    jm_putF_3__hSOS(KeyFactoryInitializer__uget_logUtil(this), jgetf_START(KeyFactoryInitializer__uget_commonStrings(this)), this, jgetf_INIT(KeyFactoryInitializer__uget_commonStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_initWithRange_2__hII(SmallIntegerSingletonFactory__s_getInstance_0(), 720, 6)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

