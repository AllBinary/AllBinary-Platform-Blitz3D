; jpackage org.allbinary.game.init
; jclass BaseGameInitialization extends Object implements GameInitializationInterface
; jfield BaseGameInitialization resourceInitializationArray portion initialized EARLY_RESOURCES GAME_RESOURCES EARLY_CHANGABLE_RESOURCES GAME_CHANGABLE_RESOURCES gameInitialized allLoaded
Global BaseGameInitialization__sinit% = 0
Global BaseGameInitialization__sv_NULL_BASE_GAME_INITIALIZATION% = 0
Function BaseGameInitialization__sget_NULL_BASE_GAME_INITIALIZATION%()
    BaseGameInitialization__clinit()
    Return BaseGameInitialization__sv_NULL_BASE_GAME_INITIALIZATION
    Return 0
End Function
Function BaseGameInitialization__sset_NULL_BASE_GAME_INITIALIZATION%(v%)
    BaseGameInitialization__clinit()
    BaseGameInitialization__sv_NULL_BASE_GAME_INITIALIZATION = v
    Return v
    Return 0
End Function
Function BaseGameInitialization__clinit%()
    If (BaseGameInitialization__sinit <> 0) Then
        Return 0
    EndIf
    BaseGameInitialization__sinit = 1
    Object__clinit()
    BaseGameInitialization__sv_NULL_BASE_GAME_INITIALIZATION = BaseGameInitialization__new_2(jr_newArray(0), 0)
    Return 0
    Return 0
End Function
Function BaseGameInitialization__initFields%(this%)
    BaseGameInitialization__uset_EARLY_RESOURCES(this, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    BaseGameInitialization__uset_GAME_RESOURCES(this, 1)
    If (jexc <> 0) Then
        Return 0
    EndIf
    BaseGameInitialization__uset_EARLY_CHANGABLE_RESOURCES(this, 2)
    If (jexc <> 0) Then
        Return 0
    EndIf
    BaseGameInitialization__uset_GAME_CHANGABLE_RESOURCES(this, 3)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BaseGameInitialization__init_2%(this%, p_resourceInitializationArray%, p_portion%)
    Local l_resourceInitializationArray%, l_portion%
    l_resourceInitializationArray = p_resourceInitializationArray
    l_portion = p_portion
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    BaseGameInitialization__initFields(this)
    BaseGameInitialization__uset_resourceInitializationArray(this, l_resourceInitializationArray)
    BaseGameInitialization__uset_portion(this, l_portion)
    Return 0
    Return 0
End Function
Function BaseGameInitialization__new_2%(p_resourceInitializationArray%, p_portion%)
    Local this%
    BaseGameInitialization__clinit()
    this = jnew(jcid_BaseGameInitialization, jsize_BaseGameInitialization)
    BaseGameInitialization__init_2(this, p_resourceInitializationArray, p_portion)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function BaseGameInitialization__m_initKey_1__pI%(this%, p_portion%)
    Local l_portion%
    l_portion = p_portion
    Return 0
    Return 0
End Function
Function BaseGameInitialization__m_initKeyMapping_2__pOI%(this%, p_abeClientInformation%, p_portion%)
    Local l_abeClientInformation%, l_portion%
    l_abeClientInformation = p_abeClientInformation
    l_portion = p_portion
    If (jm_isChangedFeature_1__hU(ChangedGameFeatureListener__s_getInstance_0(), jgetf_INPUT_MAPPING(InputFeatureFactory__s_getInstance_0())) <> 0) Then
        jm_init_1__hO__xAbeClientInformationInterface(jm_getPersistentInputMappingInstance_0(PlatformInputMappingFactory__s_getInstance_0()), l_abeClientInformation)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_addNormalPortion_2__hIS(ProgressCanvasFactory__s_getInstance_0(), 50, jr_str(jls_49b2129680e9e9bf))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_remove_1__hU(ChangedGameFeatureListener__s_getInstance_0(), jgetf_INPUT_MAPPING(InputFeatureFactory__s_getInstance_0()))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function BaseGameInitialization__m_init_3__pOOI%(this%, p_abeClientInformation%, p_commandListener%, p_level%)
    Local l_abeClientInformation%, l_commandListener%, l_level%, l_resourceLoadingLevelFactory%
    Local jt_0%, jt_1%, l_localPortion%, l_progressCanvas%
    l_abeClientInformation = p_abeClientInformation
    l_commandListener = p_commandListener
    l_level = p_level
    l_resourceLoadingLevelFactory = ResourceLoadingLevelFactory__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jt_1 = (jm_isInitialized_0(this) = 0)
    If jt_1 Then
        jt_0 = (l_level = jm_getLevel_0(jgetf_LOAD_ALL(l_resourceLoadingLevelFactory)))
        If Not jt_0 Then
            jt_0 = (l_level = jm_getLevel_0(jgetf_LOAD_EARLY(l_resourceLoadingLevelFactory)))
        EndIf
        jt_1 = (jt_0)
    EndIf
    If jt_1 Then
        l_localPortion = 40
        If (l_level = jm_getLevel_0(jgetf_LOAD_EARLY(l_resourceLoadingLevelFactory))) Then
            l_localPortion = 8
        EndIf
        jm_setInitialized_1__hZ(this, 1)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_initKey_1__hI(this, jm_getPortion_0(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_initKeyMapping_2__hOI__xAbeClientInformationInterface_int(this, l_abeClientInformation, jm_getPortion_0(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_init_0(GameKeyEventFactory__s_getInstance_0())
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_progressCanvas = ProgressCanvasFactory__s_getInstance_0()
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_addNormalPortion_2__hIS(l_progressCanvas, l_localPortion, jr_str(jls_76fa02a8921a89cf))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_init_1__hU(BasicTouchInputFactory__s_getInstance_0(), jm_getInputMapping_0(jm_getPersistentInputMappingInstance_0(PlatformInputMappingFactory__s_getInstance_0())))
        If (jexc <> 0) Then
            Return 0
        EndIf
        CancelTouchButtonInputFactory__s_getInstance_0()
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_addNormalPortion_2__hIS(l_progressCanvas, l_localPortion, jr_str(jls_e3e33d298b0c326d))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_init_0(CompleteMotionGestureInputToGameMotionGestureInput__s_getInstance_0())
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_addNormalPortion_2__hIS(l_progressCanvas, l_localPortion, jr_str(jls_305d10799de3a769))
        If (jexc <> 0) Then
            Return 0
        EndIf
        GameFeatureImageCacheFactory__s_init_0()
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_addNormalPortion_2__hIS(l_progressCanvas, l_localPortion, jr_str(jls_823628b3ede957c8))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_init_0(jr_aget(BaseGameInitialization__uget_resourceInitializationArray(this), BaseGameInitialization__uget_EARLY_RESOURCES(this)))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function BaseGameInitialization__m_resourceInitialization_1__pI%(this%, p_level%)
    Local l_level%, l_resourceLoadingLevelFactory%, jt_0%, jt_1%
    l_level = p_level
    l_resourceLoadingLevelFactory = ResourceLoadingLevelFactory__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jt_0 = (jm_resourceAnimationChange_0(this) <> 0)
    If jt_0 Then
        jt_0 = (l_level = jm_getLevel_0(jgetf_LOAD_EARLY(l_resourceLoadingLevelFactory)))
    EndIf
    If jt_0 Then
        jm_clearResources_0(this)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_init_0(jr_aget(BaseGameInitialization__uget_resourceInitializationArray(this), BaseGameInitialization__uget_EARLY_CHANGABLE_RESOURCES(this)))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    jt_1 = (jm_resourceAnimationChange_0(this) <> 0)
    If jt_1 Then
        jt_1 = (l_level = jm_getLevel_0(jgetf_LOAD_ALL(l_resourceLoadingLevelFactory)))
    EndIf
    If jt_1 Then
        If (BaseGameInitialization__uget_allLoaded(this) <> 0) Then
            jm_clearResources_0(this)
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        If (jm_size_0(jm_getList_0(FeaturedAnimationInterfaceFactoryInterfaceFactory__s_getInstance_0())) = 0) Then
            jm_init_0(jr_aget(BaseGameInitialization__uget_resourceInitializationArray(this), BaseGameInitialization__uget_EARLY_CHANGABLE_RESOURCES(this)))
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        jm_init_0(jr_aget(BaseGameInitialization__uget_resourceInitializationArray(this), BaseGameInitialization__uget_GAME_CHANGABLE_RESOURCES(this)))
        If (jexc <> 0) Then
            Return 0
        EndIf
        BaseGameInitialization__uset_allLoaded(this, 1)
    EndIf
    Return 0
    Return 0
End Function
Function BaseGameInitialization__m_resourceAnimationChange_0%(this%)
    Local l_changedGameFeatureListener%, l_gameConfigurationCentral%
    l_changedGameFeatureListener = ChangedGameFeatureListener__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_gameConfigurationCentral = GameConfigurationCentral__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_isChangedGameConfiguration_1__hU(l_changedGameFeatureListener, jgetf_SCALE(l_gameConfigurationCentral)) <> 0) Then
        Return 1
    EndIf
    If (jm_isChangedFeature_1__hU(ChangedGameFeatureListener__s_getInstance_0(), jgetf_STATIC(MainFeatureFactory__s_getInstance_0())) <> 0) Then
        Return 1
    EndIf
    Return 0
    Return 0
    Return 0
End Function
Function BaseGameInitialization__m_clearResources_0%(this%)
    Local l_featuredAnimationInterfaceFactoryInterfaceFactory%
    BaseGameInitialization__uset_allLoaded(this, 0)
    GameFeatureImageCacheFactory__s_releaseAll_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_featuredAnimationInterfaceFactoryInterfaceFactory = FeaturedAnimationInterfaceFactoryInterfaceFactory__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_clear_0(l_featuredAnimationInterfaceFactoryInterfaceFactory)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_clear_0(FeaturedResourceRelativeRelationshipFactory__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BaseGameInitialization__m_setGameInitialized_1__pZ%(this%, p_gameInitialized%)
    Local l_gameInitialized%
    l_gameInitialized = p_gameInitialized
    BaseGameInitialization__uset_gameInitialized(this, l_gameInitialized)
    Return 0
    Return 0
End Function
Function BaseGameInitialization__m_isGameInitialized_0%(this%)
    Return BaseGameInitialization__uget_gameInitialized(this)
    Return 0
    Return 0
End Function
Function BaseGameInitialization__m_getPortion_0%(this%)
    Return BaseGameInitialization__uget_portion(this)
    Return 0
    Return 0
End Function
Function BaseGameInitialization__m_setInitialized_1__pZ%(this%, p_initialized%)
    Local l_initialized%
    l_initialized = p_initialized
    BaseGameInitialization__uset_initialized(this, l_initialized)
    Return 0
    Return 0
End Function
Function BaseGameInitialization__m_isInitialized_0%(this%)
    Return BaseGameInitialization__uget_initialized(this)
    Return 0
    Return 0
End Function
; jstr jls_305d10799de3a769 "Motion Input"
; jstr jls_49b2129680e9e9bf "Game Keys"
; jstr jls_76fa02a8921a89cf "Game Key Events"
; jstr jls_823628b3ede957c8 "Image Cache"
; jstr jls_e3e33d298b0c326d "Touch Input"

