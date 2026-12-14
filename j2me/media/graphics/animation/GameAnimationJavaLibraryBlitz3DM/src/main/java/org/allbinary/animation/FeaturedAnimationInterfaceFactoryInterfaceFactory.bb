; jpackage org.allbinary.animation
; jclass FeaturedAnimationInterfaceFactoryInterfaceFactory extends FeaturedResourceFactory
Global FeaturedAnimationInterfaceFactoryInterfaceFactory__sinit% = 0
Global FeaturedAnimationInterfaceFactoryInterfaceFactory__sv_INSTANCE% = 0
Function FeaturedAnimationInterfaceFactoryInterfaceFactory__sget_INSTANCE%()
    FeaturedAnimationInterfaceFactoryInterfaceFactory__clinit()
    Return FeaturedAnimationInterfaceFactoryInterfaceFactory__sv_INSTANCE
    Return 0
End Function
Function FeaturedAnimationInterfaceFactoryInterfaceFactory__sset_INSTANCE%(v%)
    FeaturedAnimationInterfaceFactoryInterfaceFactory__clinit()
    FeaturedAnimationInterfaceFactoryInterfaceFactory__sv_INSTANCE = v
    Return v
    Return 0
End Function
Function FeaturedAnimationInterfaceFactoryInterfaceFactory__clinit%()
    If (FeaturedAnimationInterfaceFactoryInterfaceFactory__sinit <> 0) Then
        Return 0
    EndIf
    FeaturedAnimationInterfaceFactoryInterfaceFactory__sinit = 1
    FeaturedResourceFactory__clinit()
    FeaturedAnimationInterfaceFactoryInterfaceFactory__sv_INSTANCE = FeaturedAnimationInterfaceFactoryInterfaceFactory__new_0()
    Return 0
    Return 0
End Function
Function FeaturedAnimationInterfaceFactoryInterfaceFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function FeaturedAnimationInterfaceFactoryInterfaceFactory__init_0%(this%)
    FeaturedResourceFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    FeaturedAnimationInterfaceFactoryInterfaceFactory__initFields(this)
    Return 0
    Return 0
End Function
Function FeaturedAnimationInterfaceFactoryInterfaceFactory__new_0%()
    Local this%
    FeaturedAnimationInterfaceFactoryInterfaceFactory__clinit()
    this = jnew(jcid_FeaturedAnimationInterfaceFactoryInterfaceFactory, jsize_FeaturedAnimationInterfaceFactoryInterfaceFactory)
    FeaturedAnimationInterfaceFactoryInterfaceFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function FeaturedAnimationInterfaceFactoryInterfaceFactory__s_getInstance_0%()
    FeaturedAnimationInterfaceFactoryInterfaceFactory__clinit()
    Return FeaturedAnimationInterfaceFactoryInterfaceFactory__sget_INSTANCE()
    Return 0
    Return 0
End Function
Function FeaturedAnimationInterfaceFactoryInterfaceFactory__m_getRectangle_1__pS%(this%, p_resource%)
    Local l_resource%
    l_resource = p_resource
    Return jm_getRectangleXY_3__hSII(this, l_resource, 0, 0)
    Return 0
    Return 0
End Function
Function FeaturedAnimationInterfaceFactoryInterfaceFactory__m_getRectangleXY_3__pSII%(this%, p_resource%, p_x%, p_y%)
    Local l_resource%, l_x%, l_y%, l_pointFactory%, l_list%, l_scale%, l_size%, l_index%, jfirst_N69194%
    Local l_featureInterface%, l_rectangle%
    l_resource = p_resource
    l_x = p_x
    l_y = p_y
    l_pointFactory = PointFactory__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_list = jm_getList_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_scale = jm_intValue_0(jm_getValue_0(jgetf_SCALE(GameConfigurationCentral__s_getInstance_0())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_size = jm_size_0(jm_getList_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = 0
    jfirst_N69194 = 1
    Repeat
        If (Not jfirst_N69194) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N69194 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        l_featureInterface = jr_aget(jgetf_objectArray(l_list), l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_isFeature_0(l_featureInterface) <> 0) Then
            l_rectangle = jm_getRectangle_1__hS(l_featureInterface, l_resource)
            If (jexc <> 0) Then
                Exit
            EndIf
            If (l_rectangle <> RectangleFactory__sget_SINGLETON()) Then
                Return Rectangle__new_3(jm_createXY_2__hII(l_pointFactory, l_x, l_y), (jishr(((jm_getWidth_0(l_rectangle) * l_scale)), 1)), (jishr(((jm_getHeight_0(l_rectangle) * l_scale)), 1)))
            EndIf
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    jthrow(Exception__new_1(jm_toString_0(jm_append_1__hS(jm_append_1__hS(StringMaker__new_0(), jr_str(jls_93c635bc77236225)), l_resource))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function FeaturedAnimationInterfaceFactoryInterfaceFactory__m_getProcedural_1__pS%(this%, p_resource%)
    Local l_resource%
    l_resource = p_resource
    Return jm_getBasicAnimationInterfaceFactoryInstance_1__hS(this, l_resource)
    Return 0
    Return 0
End Function
Function FeaturedAnimationInterfaceFactoryInterfaceFactory__m_get_1__pS%(this%, p_resource%)
    Local l_resource%
    l_resource = p_resource
    Return jm_getBasicAnimationInterfaceFactoryInstance_1__hS(this, l_resource)
    Return 0
    Return 0
End Function
Function FeaturedAnimationInterfaceFactoryInterfaceFactory__m_getBasicAnimationInterfaceFactoryInstance_1__pS%(this%, p_resource%)
    Local l_resource%, l_list%, l_resourceTypeAvailableList%, l_size%, l_featureInterface%, l_animationInterfaceFactoryInterface%
    Local l_index%, jfirst_N70186%, l_NO_ANIMATION_AVAILABLE_FROM%, l_FOR_FACTORIES%, l_FOR_RESOURCE%
    Local l_HAS_KEY%, l_RESOURCES_LABEL%, l_stringBuffer%, l_size2%, jfirst_N71431%, jfirst_N71672%
    Local jfirst_N70550%, l_result%
    l_resource = p_resource
    l_list = jm_getList_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_resourceTypeAvailableList = BasicArrayListD__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_size = jm_size_0(jm_getList_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_featureInterface = 0
    l_animationInterfaceFactoryInterface = 0
    l_index = 0
    jfirst_N70186 = 1
    Repeat
        If (Not jfirst_N70186) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N70186 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        l_featureInterface = jr_aget(jgetf_objectArray(l_list), l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_isFeature_0(l_featureInterface) <> 0) Then
            jm_add_1__hO__xFeatureResourceAnimationInterfaceFactoryInterface(l_resourceTypeAvailableList, l_featureInterface)
            If (jexc <> 0) Then
                Exit
            EndIf
            l_animationInterfaceFactoryInterface = jm_getBasicAnimationInterfaceFactoryInstance_1__hS(l_featureInterface, l_resource)
            If (jexc <> 0) Then
                Exit
            EndIf
            If (l_animationInterfaceFactoryInterface <> NullAnimationFactory__sget_NULL_NOT_FOR_USE_ANIMATION_FACTORY()) Then
                Return l_animationInterfaceFactoryInterface
            EndIf
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_size_0(l_resourceTypeAvailableList) > 0) Then
        l_NO_ANIMATION_AVAILABLE_FROM = jr_str(jls_1e881da0f13dfddc)
        l_FOR_FACTORIES = jr_str(jls_1eff2ab1cadb9906)
        l_FOR_RESOURCE = jr_str(jls_412c717440eb1752)
        l_HAS_KEY = jr_str(jls_022787745999de31)
        l_RESOURCES_LABEL = jr_str(jls_4b60d7096c6d45cb)
        l_stringBuffer = StringMaker__new_0()
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_append_1__hS(l_stringBuffer, l_NO_ANIMATION_AVAILABLE_FROM)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_appendint_1__hI(l_stringBuffer, jm_size_0(l_resourceTypeAvailableList))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_append_1__hS(l_stringBuffer, jgetf_FORWARD_SLASH(CommonSeps__s_getInstance_0()))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_appendint_1__hI(l_stringBuffer, l_size)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_append_1__hS(l_stringBuffer, l_FOR_FACTORIES)
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_size2 = jm_size_0(l_resourceTypeAvailableList)
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_index = 0
        jfirst_N71431 = 1
        Repeat
            If (Not jfirst_N71431) Then
                l_index = (l_index + 1)
            EndIf
            jfirst_N71431 = 0
            If (Not (l_index < l_size2)) Then
                Exit
            EndIf
            jm_append_1__hS(l_stringBuffer, jm_toString_0(jm_get_1__hI(l_resourceTypeAvailableList, l_index)))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_append_1__hS(l_stringBuffer, jgetf_COMMA_SEP(CommonSeps__s_getInstance_0()))
            If (jexc <> 0) Then
                Exit
            EndIf
        Forever
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_append_1__hS(l_stringBuffer, l_FOR_RESOURCE)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_append_1__hS(l_stringBuffer, l_resource)
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_index = 0
        jfirst_N71672 = 1
        Repeat
            If (Not jfirst_N71672) Then
                l_index = (l_index + 1)
            EndIf
            jfirst_N71672 = 0
            If (Not (l_index < l_size)) Then
                Exit
            EndIf
            jm_append_1__hS(l_stringBuffer, jgetf_NEW_LINE(CommonSeps__s_getInstance_0()))
            If (jexc <> 0) Then
                Exit
            EndIf
            l_featureInterface = jr_aget(jgetf_objectArray(l_list), l_index)
            If (jexc <> 0) Then
                Exit
            EndIf
            If (jm_isFeature_0(l_featureInterface) <> 0) Then
                jm_append_1__hS(l_stringBuffer, jm_toString_1__hO__xFeatureResourceAnimationInterfaceFactoryInterface(StringUtil__s_getInstance_0(), l_featureInterface))
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_append_1__hS(l_stringBuffer, l_HAS_KEY)
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_appendint_1__hI(l_stringBuffer, jm_size_0(jm_getHashtable_0(l_featureInterface)))
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_append_1__hS(l_stringBuffer, l_RESOURCES_LABEL)
                If (jexc <> 0) Then
                    Exit
                EndIf
            EndIf
        Forever
        If (jexc <> 0) Then
            Return 0
        EndIf
        jthrow(Exception__new_1(jm_toString_0(l_stringBuffer)))
        If (jexc <> 0) Then
            Return 0
        EndIf
    Else
        l_stringBuffer = StringMaker__new_0()
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_index = 0
        jfirst_N70550 = 1
        Repeat
            If (Not jfirst_N70550) Then
                l_index = (l_index + 1)
            EndIf
            jfirst_N70550 = 0
            If (Not (l_index < l_size)) Then
                Exit
            EndIf
            l_featureInterface = jr_aget(jgetf_objectArray(l_list), l_index)
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_append_1__hS(l_stringBuffer, jm_toString_0(l_featureInterface))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_append_1__hS(l_stringBuffer, jgetf_SPACE(CommonSeps__s_getInstance_0()))
            If (jexc <> 0) Then
                Exit
            EndIf
        Forever
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_result = jm_toString_0(l_stringBuffer)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_delete_2__hII(l_stringBuffer, 0, jm_length_0(l_stringBuffer))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jthrow(Exception__new_1(jm_toString_0(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(l_stringBuffer, jr_str(jls_f37844fa7c81aa01)), l_resource), jr_str(jls_ace0460b2bd0ecf5)), l_result))))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_022787745999de31 " has: "
; jstr jls_1e881da0f13dfddc "No animation available from: "
; jstr jls_1eff2ab1cadb9906 " factories: "
; jstr jls_412c717440eb1752 " for Resource: "
; jstr jls_4b60d7096c6d45cb " resources "
; jstr jls_93c635bc77236225 "No rectangle available for current feature selection or Resource: "
; jstr jls_ace0460b2bd0ecf5 " Resource Factories Available: "
; jstr jls_f37844fa7c81aa01 "No feature resource type available for Resource: "

