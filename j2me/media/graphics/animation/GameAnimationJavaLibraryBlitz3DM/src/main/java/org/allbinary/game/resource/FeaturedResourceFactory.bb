; jpackage org.allbinary.game.resource
; jclass FeaturedResourceFactory extends Object
; jfield FeaturedResourceFactory logUtil list commonStrings ANIMATION_FEATURES IMAGE_LABEL IMAGE_GRAPHICS_ARRAY IMAGE_GRAPHICS_ROTATION SPRITE_QUARTER SPRITE_FULL IS_LOADING_LEVEL_LABEL IS_FEATURE GAME_FEATURE_CONTROLLED
Global FeaturedResourceFactory__sinit% = 0
Function FeaturedResourceFactory__clinit%()
    If (FeaturedResourceFactory__sinit <> 0) Then
        Return 0
    EndIf
    FeaturedResourceFactory__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function FeaturedResourceFactory__initFields%(this%)
    FeaturedResourceFactory__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    FeaturedResourceFactory__uset_list(this, BasicArrayListD__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    FeaturedResourceFactory__uset_commonStrings(this, CommonStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    FeaturedResourceFactory__uset_ANIMATION_FEATURES(this, jr_str(jls_030ed44ce1744b9f))
    If (jexc <> 0) Then
        Return 0
    EndIf
    FeaturedResourceFactory__uset_IMAGE_LABEL(this, jr_str(jls_6059e030285f2760))
    If (jexc <> 0) Then
        Return 0
    EndIf
    FeaturedResourceFactory__uset_IMAGE_GRAPHICS_ARRAY(this, jr_str(jls_3add8e06dd2105df))
    If (jexc <> 0) Then
        Return 0
    EndIf
    FeaturedResourceFactory__uset_IMAGE_GRAPHICS_ROTATION(this, jr_str(jls_88b865c75bd900b5))
    If (jexc <> 0) Then
        Return 0
    EndIf
    FeaturedResourceFactory__uset_SPRITE_QUARTER(this, jr_str(jls_a1f21767b96b7841))
    If (jexc <> 0) Then
        Return 0
    EndIf
    FeaturedResourceFactory__uset_SPRITE_FULL(this, jr_str(jls_12f5bd6fc8b9bba4))
    If (jexc <> 0) Then
        Return 0
    EndIf
    FeaturedResourceFactory__uset_IS_LOADING_LEVEL_LABEL(this, jr_str(jls_12e0d8fc16ed2eb6))
    If (jexc <> 0) Then
        Return 0
    EndIf
    FeaturedResourceFactory__uset_IS_FEATURE(this, jr_str(jls_00db7d915ff8d0d7))
    If (jexc <> 0) Then
        Return 0
    EndIf
    FeaturedResourceFactory__uset_GAME_FEATURE_CONTROLLED(this, jr_str(jls_9800be9c94534ad1))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function FeaturedResourceFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    FeaturedResourceFactory__initFields(this)
    Return 0
    Return 0
End Function
Function FeaturedResourceFactory__new_0%()
    Local this%
    FeaturedResourceFactory__clinit()
    this = jnew(jcid_FeaturedResourceFactory, jsize_FeaturedResourceFactory)
    FeaturedResourceFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function FeaturedResourceFactory__m_init_1__pI%(this%, p_level%)
    Local l_level%, l_size%, l_index%, jfirst_N68986%, l_featureInterface%, l_isLoadingLevel%
    Local l_isFeature%, l_features%, l_graphicsFeatureFactory%, l_stringBuffer%
    l_level = p_level
    l_size = jm_size_0(FeaturedResourceFactory__uget_list(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = 0
    jfirst_N68986 = 1
    Repeat
        If (Not jfirst_N68986) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N68986 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        l_featureInterface = jr_aget(jgetf_objectArray(FeaturedResourceFactory__uget_list(this)), l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_isLoadingLevel = jm_isLoadingLevel_1__hI(l_featureInterface, l_level)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_isFeature = jm_isFeature_0(l_featureInterface)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_putF_3__hSOS(FeaturedResourceFactory__uget_logUtil(this), jm_toString_0(jm_appendboolean_1__hZ(jm_append_1__hS(jm_appendboolean_1__hZ(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(StringMaker__new_0(), FeaturedResourceFactory__uget_GAME_FEATURE_CONTROLLED(this)), jm_toString_0(l_featureInterface)), FeaturedResourceFactory__uget_IS_LOADING_LEVEL_LABEL(this)), jm_getLevelString_1__hI(ResourceLoadingLevelFactory__s_getInstance_0(), l_level)), jgetf_COLON_SEP(CommonSeps__s_getInstance_0())), l_isLoadingLevel), FeaturedResourceFactory__uget_IS_FEATURE(this)), l_isFeature)), this, jgetf_INIT(FeaturedResourceFactory__uget_commonStrings(this)))
        If (jexc <> 0) Then
            Exit
        EndIf
        If ((l_isLoadingLevel <> 0) And (l_isFeature <> 0)) Then
            jm_init_1__hI(l_featureInterface, l_level)
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_features = Features__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_graphicsFeatureFactory = GraphicsFeatureFactory__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_stringBuffer = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, FeaturedResourceFactory__uget_ANIMATION_FEATURES(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendboolean_1__hZ(l_stringBuffer, jm_isFeature_1__hU(l_features, jgetf_VECTOR_GRAPHICS(l_graphicsFeatureFactory)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, FeaturedResourceFactory__uget_IMAGE_LABEL(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendboolean_1__hZ(l_stringBuffer, jm_isFeature_1__hU(l_features, jgetf_IMAGE_GRAPHICS(l_graphicsFeatureFactory)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_putF_3__hSOS(FeaturedResourceFactory__uget_logUtil(this), jm_toString_0(l_stringBuffer), this, jgetf_INIT(FeaturedResourceFactory__uget_commonStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_isFeature_1__hU(l_features, jgetf_IMAGE_GRAPHICS(l_graphicsFeatureFactory)) <> 0) Then
        jm_delete_2__hII(l_stringBuffer, 0, jm_length_0(l_stringBuffer))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_append_1__hS(l_stringBuffer, FeaturedResourceFactory__uget_IMAGE_GRAPHICS_ARRAY(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_appendboolean_1__hZ(l_stringBuffer, jm_isFeature_1__hU(l_features, jgetf_IMAGE_TO_ARRAY_GRAPHICS(l_graphicsFeatureFactory)))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_append_1__hS(l_stringBuffer, FeaturedResourceFactory__uget_IMAGE_GRAPHICS_ROTATION(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_appendboolean_1__hZ(l_stringBuffer, jm_isFeature_1__hU(l_features, jgetf_IMAGE_TO_ARRAY_GRAPHICS(l_graphicsFeatureFactory)))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_append_1__hS(l_stringBuffer, FeaturedResourceFactory__uget_SPRITE_QUARTER(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_appendboolean_1__hZ(l_stringBuffer, jm_isFeature_1__hU(l_features, jgetf_SPRITE_QUARTER_ROTATION_GRAPHICS(l_graphicsFeatureFactory)))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_append_1__hS(l_stringBuffer, FeaturedResourceFactory__uget_SPRITE_FULL(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_appendboolean_1__hZ(l_stringBuffer, jm_isFeature_1__hU(l_features, jgetf_SPRITE_FULL_GRAPHICS(l_graphicsFeatureFactory)))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_putF_3__hSOS(FeaturedResourceFactory__uget_logUtil(this), jm_toString_0(l_stringBuffer), this, jgetf_INIT(FeaturedResourceFactory__uget_commonStrings(this)))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function FeaturedResourceFactory__m_clear_0%(this%)
    jm_clear_0(FeaturedResourceFactory__uget_list(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function FeaturedResourceFactory__m_add_1__pO%(this%, p_featureInterface%)
    Local l_featureInterface%
    l_featureInterface = p_featureInterface
    jm_putF_3__hSOS(FeaturedResourceFactory__uget_logUtil(this), jm_toString_0(jm_append_1__hS(jm_append_1__hS(StringMaker__new_0(), jgetf_START_LABEL(CommonLabels__s_getInstance_0())), jm_toString_1__hO__xGameFeatureControlledInterface(StringUtil__s_getInstance_0(), l_featureInterface))), this, jgetf_ADD(FeaturedResourceFactory__uget_commonStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hO__xGameFeatureControlledInterface(FeaturedResourceFactory__uget_list(this), l_featureInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function FeaturedResourceFactory__m_getList_0%(this%)
    Return FeaturedResourceFactory__uget_list(this)
    Return 0
    Return 0
End Function
; jstr jls_00db7d915ff8d0d7 " isFeature: "
; jstr jls_030ed44ce1744b9f "Animation Features: Vector: "
; jstr jls_12e0d8fc16ed2eb6 " isLoadingLevel "
; jstr jls_12f5bd6fc8b9bba4 " Sprite Full: "
; jstr jls_3add8e06dd2105df "Image Array: "
; jstr jls_6059e030285f2760 " Image: "
; jstr jls_88b865c75bd900b5 "Image Rotate: "
; jstr jls_9800be9c94534ad1 "GameFeatureControlledInterface: "
; jstr jls_a1f21767b96b7841 " Sprite Quarter: "

