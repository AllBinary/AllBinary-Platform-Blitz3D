; jpackage org.allbinary.game.init
; jclass CommonGameInitialization extends BaseGameInitialization
; jfield CommonGameInitialization commonStrings
Global CommonGameInitialization__sinit% = 0
Function CommonGameInitialization__clinit%()
    If (CommonGameInitialization__sinit <> 0) Then
        Return 0
    EndIf
    CommonGameInitialization__sinit = 1
    BaseGameInitialization__clinit()
    Return 0
    Return 0
End Function
Function CommonGameInitialization__initFields%(this%)
    CommonGameInitialization__uset_commonStrings(this, CommonStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CommonGameInitialization__init_2%(this%, p_resourceInitializationArray%, p_portion%)
    Local l_resourceInitializationArray%, l_portion%
    l_resourceInitializationArray = p_resourceInitializationArray
    l_portion = p_portion
    BaseGameInitialization__init_2(this, l_resourceInitializationArray, l_portion)
    If (jexc <> 0) Then
        Return 0
    EndIf
    CommonGameInitialization__initFields(this)
    Return 0
    Return 0
End Function
Function CommonGameInitialization__new_2%(p_resourceInitializationArray%, p_portion%)
    Local this%
    CommonGameInitialization__clinit()
    this = jnew(jcid_CommonGameInitialization, jsize_CommonGameInitialization)
    CommonGameInitialization__init_2(this, p_resourceInitializationArray, p_portion)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function CommonGameInitialization__m_init_3__pOOI%(this%, p_abeClientInformation%, p_commandListener%, p_level%)
    Local l_abeClientInformation%, l_commandListener%, l_level%, l_resourceLoadingLevelFactory%
    Local jt_0%, l_progressCanvas%
    l_abeClientInformation = p_abeClientInformation
    l_commandListener = p_commandListener
    l_level = p_level
    BaseGameInitialization__m_init_3__hOOI__xAbeClientInformationInterface_CommandListener_int(this, l_abeClientInformation, l_commandListener, l_level)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_resourceLoadingLevelFactory = ResourceLoadingLevelFactory__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jt_0 = (jm_isGameInitialized_0(this) = 0)
    If jt_0 Then
        jt_0 = (l_level = jm_getLevel_0(jgetf_LOAD_ALL(l_resourceLoadingLevelFactory)))
    EndIf
    If jt_0 Then
        jm_setGameInitialized_1__hZ(this, 1)
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_progressCanvas = ProgressCanvasFactory__s_getInstance_0()
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_init_0(SmallIntegerSingletonFactory__s_getInstance_0())
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_addNormalPortion_2__hIS(l_progressCanvas, 50, jr_str(jls_f74464bfee536684))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_init_0(PointFactory__s_getInstance_0())
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_addNormalPortion_2__hIS(l_progressCanvas, 50, jr_str(jls_75dd5f1160a3f02b))
        If (jexc <> 0) Then
            Return 0
        EndIf
        AngleFactory__s_getInstance_0()
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_addNormalPortion_2__hIS(l_progressCanvas, 50, jr_str(jls_2fa76adbb6d92527))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_initGame_0(this)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_init_0(jr_aget(CommonGameInitialization__uget_resourceInitializationArray(this), CommonGameInitialization__uget_GAME_RESOURCES(this)))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    BaseGameInitialization__m_resourceInitialization_1__hI(this, l_level)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CommonGameInitialization__m_initGame_0%(this%)
    jthrow(Exception__new_1(jgetf_NOT_IMPLEMENTED(CommonGameInitialization__uget_commonStrings(this))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_2fa76adbb6d92527 "Angles"
; jstr jls_75dd5f1160a3f02b "Points"
; jstr jls_f74464bfee536684 "Integers"

