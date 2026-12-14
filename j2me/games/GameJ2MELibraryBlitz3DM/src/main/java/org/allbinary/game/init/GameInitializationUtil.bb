; jpackage org.allbinary.game.init
; jclass GameInitializationUtil extends Object
; jfield GameInitializationUtil EVENT
Global GameInitializationUtil__sinit% = 0
Global GameInitializationUtil__sv_instance% = 0
Function GameInitializationUtil__sget_instance%()
    GameInitializationUtil__clinit()
    Return GameInitializationUtil__sv_instance
    Return 0
End Function
Function GameInitializationUtil__sset_instance%(v%)
    GameInitializationUtil__clinit()
    GameInitializationUtil__sv_instance = v
    Return v
    Return 0
End Function
Function GameInitializationUtil__clinit%()
    If (GameInitializationUtil__sinit <> 0) Then
        Return 0
    EndIf
    GameInitializationUtil__sinit = 1
    Object__clinit()
    GameInitializationUtil__sv_instance = GameInitializationUtil__new_0()
    Return 0
    Return 0
End Function
Function GameInitializationUtil__initFields%(this%)
    GameInitializationUtil__uset_EVENT(this, GameInitializedEvent__new_1(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GameInitializationUtil__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return GameInitializationUtil__initFields(this)
    Return 0
End Function
Function GameInitializationUtil__new_0%()
    Local this%
    GameInitializationUtil__clinit()
    this = jnew(jcid_GameInitializationUtil, jsize_GameInitializationUtil)
    GameInitializationUtil__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function GameInitializationUtil__m_initDemo_3__pOOO%(this%, p_abeClientInformation%, p_canvas%, p_gameInitializationInterfaceFactoryInterface%)
    Local l_abeClientInformation%, l_canvas%, l_gameInitializationInterfaceFactoryInterface%
    Local l_mainFeatureFactory%, l_gameInitializationInterface%, l_features%, l_resourceLoadingLevelFactory%
    l_abeClientInformation = p_abeClientInformation
    l_canvas = p_canvas
    l_gameInitializationInterfaceFactoryInterface = p_gameInitializationInterfaceFactoryInterface
    l_mainFeatureFactory = MainFeatureFactory__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_isChangedFeature_1__hU(ChangedGameFeatureListener__s_getInstance_0(), jgetf_STATIC(l_mainFeatureFactory)) <> 0) Then
        l_gameInitializationInterface = jm_getInstance_0(l_gameInitializationInterfaceFactoryInterface)
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_features = Features__s_getInstance_0()
        If (jexc <> 0) Then
            Return 0
        EndIf
        If (jm_isFeature_1__hU(l_features, jgetf_LOAD_ALL(l_mainFeatureFactory)) <> 0) Then
            jm_initGame_3__hOOO__xAbeClientInformationInterface_MyCanvas_BasicBuildGameInitializerFactory(this, l_abeClientInformation, l_canvas, l_gameInitializationInterfaceFactoryInterface)
            If (jexc <> 0) Then
                Return 0
            EndIf
        ElseIf (jm_isFeature_1__hU(l_features, jgetf_LOAD_ONDEMAND(l_mainFeatureFactory)) <> 0) Then
            l_resourceLoadingLevelFactory = ResourceLoadingLevelFactory__s_getInstance_0()
            If (jexc <> 0) Then
                Return 0
            EndIf
            jm_init_3__hOUI(l_gameInitializationInterface, l_abeClientInformation, jm_getCustomCommandListener_0(l_canvas), jm_getLevel_0(jgetf_LOAD_EARLY(l_resourceLoadingLevelFactory)))
            If (jexc <> 0) Then
                Return 0
            EndIf
            jm_setResourceLoadingLevel_1__hU(GameInitializationUtil__uget_EVENT(this), jgetf_LOAD_EARLY(l_resourceLoadingLevelFactory))
            If (jexc <> 0) Then
                Return 0
            EndIf
        Else
            jthrow(Exception__new_1(jr_str(jls_09b65ee19710fc38)))
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        jm_fireEvent_1__hO(GameInitializedEventHandler__s_getInstance_0(), GameInitializationUtil__uget_EVENT(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function GameInitializationUtil__m_initGame_3__pOOO%(this%, p_abeClientInformation%, p_canvas%, p_gameInitializationInterfaceFactoryInterface%)
    Local l_abeClientInformation%, l_canvas%, l_gameInitializationInterfaceFactoryInterface%
    Local l_gameInitializationInterface%, l_resourceLoadingLevelFactory%
    l_abeClientInformation = p_abeClientInformation
    l_canvas = p_canvas
    l_gameInitializationInterfaceFactoryInterface = p_gameInitializationInterfaceFactoryInterface
    If (jm_isChangedFeature_1__hU(ChangedGameFeatureListener__s_getInstance_0(), jgetf_STATIC(MainFeatureFactory__s_getInstance_0())) <> 0) Then
        l_gameInitializationInterface = jm_getInstance_0(l_gameInitializationInterfaceFactoryInterface)
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_resourceLoadingLevelFactory = ResourceLoadingLevelFactory__s_getInstance_0()
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_init_3__hOUI(l_gameInitializationInterface, l_abeClientInformation, jm_getCustomCommandListener_0(l_canvas), jm_getLevel_0(jgetf_LOAD_ALL(l_resourceLoadingLevelFactory)))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_setResourceLoadingLevel_1__hU(GameInitializationUtil__uget_EVENT(this), jgetf_LOAD_ALL(l_resourceLoadingLevelFactory))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_fireEvent_1__hO(GameInitializedEventHandler__s_getInstance_0(), GameInitializationUtil__uget_EVENT(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_remove_1__hU(ChangedGameFeatureListener__s_getInstance_0(), jgetf_STATIC(MainFeatureFactory__s_getInstance_0()))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function GameInitializationUtil__s_getInstance_0%()
    GameInitializationUtil__clinit()
    Return GameInitializationUtil__sget_instance()
    Return 0
    Return 0
End Function
; jstr jls_09b65ee19710fc38 "No Loading Feature Available"

