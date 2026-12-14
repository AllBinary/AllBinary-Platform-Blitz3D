; jpackage org.allbinary.game.layer.resources
; jclass GameGraphicsResourceUtil extends Object
; jfield GameGraphicsResourceUtil logUtil SPRITE QUARTER name
Global GameGraphicsResourceUtil__sinit% = 0
Global GameGraphicsResourceUtil__sv_instance% = 0
Function GameGraphicsResourceUtil__sget_instance%()
    GameGraphicsResourceUtil__clinit()
    Return GameGraphicsResourceUtil__sv_instance
    Return 0
End Function
Function GameGraphicsResourceUtil__sset_instance%(v%)
    GameGraphicsResourceUtil__clinit()
    GameGraphicsResourceUtil__sv_instance = v
    Return v
    Return 0
End Function
Function GameGraphicsResourceUtil__clinit%()
    If (GameGraphicsResourceUtil__sinit <> 0) Then
        Return 0
    EndIf
    GameGraphicsResourceUtil__sinit = 1
    Object__clinit()
    GameGraphicsResourceUtil__sv_instance = jgetf_NULL_OBJECT(NullUtil__s_getInstance_0())
    Return 0
    Return 0
End Function
Function GameGraphicsResourceUtil__initFields%(this%)
    GameGraphicsResourceUtil__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    GameGraphicsResourceUtil__uset_SPRITE(this, jr_str(jls_83e1cf3a1ff7c435))
    If (jexc <> 0) Then
        Return 0
    EndIf
    GameGraphicsResourceUtil__uset_QUARTER(this, jr_str(jls_153e2ecb2a60dc4e))
    If (jexc <> 0) Then
        Return 0
    EndIf
    GameGraphicsResourceUtil__uset_name(this, jgetf_EMPTY_STRING(StringUtil__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GameGraphicsResourceUtil__s_getInstance_0%()
    GameGraphicsResourceUtil__clinit()
    If (GameGraphicsResourceUtil__sget_instance() = jgetf_NULL_OBJECT(NullUtil__s_getInstance_0())) Then
        GameGraphicsResourceUtil__sset_instance(GameGraphicsResourceUtil__new_0())
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return GameGraphicsResourceUtil__sget_instance()
    Return 0
    Return 0
End Function
Function GameGraphicsResourceUtil__init_0%(this%)
    Local jt_0%, l_e%, l_commonStrings%
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    GameGraphicsResourceUtil__initFields(this)
    Repeat
        GameGraphicsResourceUtil__uset_name(this, jm_getString_0(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        l_commonStrings = CommonStrings__s_getInstance_0()
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_put_4__hSOSU(GameGraphicsResourceUtil__uget_logUtil(this), jgetf_EXCEPTION(l_commonStrings), this, jgetf_CONSTRUCTOR(l_commonStrings), l_e)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GameGraphicsResourceUtil__new_0%()
    Local this%
    GameGraphicsResourceUtil__clinit()
    this = jnew(jcid_GameGraphicsResourceUtil, jsize_GameGraphicsResourceUtil)
    GameGraphicsResourceUtil__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function GameGraphicsResourceUtil__m_getString_0%(this%)
    Local l_graphicsFeatureFactory%, l_graphicsFeature%, l_features%
    l_graphicsFeatureFactory = GraphicsFeatureFactory__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_graphicsFeature = jgetf_NONE(l_graphicsFeatureFactory)
    l_features = Features__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_isFeature_1__hU(l_features, jgetf_IMAGE_TO_ARRAY_GRAPHICS(l_graphicsFeatureFactory)) <> 0) Then
        l_graphicsFeature = jgetf_IMAGE_TO_ARRAY_GRAPHICS(l_graphicsFeatureFactory)
    ElseIf (jm_isFeature_1__hU(l_features, jgetf_SPRITE_FULL_GRAPHICS(l_graphicsFeatureFactory)) <> 0) Then
        l_graphicsFeature = jgetf_SPRITE_FULL_GRAPHICS(l_graphicsFeatureFactory)
    ElseIf (jm_isFeature_1__hU(l_features, jgetf_SPRITE_QUARTER_ROTATION_GRAPHICS(l_graphicsFeatureFactory)) <> 0) Then
        l_graphicsFeature = jgetf_SPRITE_QUARTER_ROTATION_GRAPHICS(l_graphicsFeatureFactory)
    ElseIf (jm_isFeature_1__hU(l_features, jgetf_IMAGE_ROTATION_ON_THE_FLY(l_graphicsFeatureFactory)) <> 0) Then
        l_graphicsFeature = jgetf_IMAGE_ROTATION_ON_THE_FLY(l_graphicsFeatureFactory)
    EndIf
    Return jm_getStringForFeature_1__hO__xGraphicsFeature(this, l_graphicsFeature)
    Return 0
    Return 0
End Function
Function GameGraphicsResourceUtil__m_getStringForFeature_1__pO%(this%, p_graphicsFeature%)
    Local l_graphicsFeature%, l_stringBuffer%, l_graphicsFeatureFactory%, l_features%, jt_0%
    l_graphicsFeature = p_graphicsFeature
    l_stringBuffer = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_graphicsFeatureFactory = GraphicsFeatureFactory__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_delete_2__hII(l_stringBuffer, 0, jm_length_0(l_stringBuffer))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_features = Features__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_isFeature_1__hU(l_features, jgetf_VECTOR_GRAPHICS(l_graphicsFeatureFactory)) <> 0) Then
    ElseIf (jm_isFeature_1__hU(l_features, jgetf_IMAGE_GRAPHICS(l_graphicsFeatureFactory)) <> 0) Then
        jt_0 = (l_graphicsFeature = jgetf_IMAGE_TO_ARRAY_GRAPHICS(l_graphicsFeatureFactory))
        If Not jt_0 Then
            jt_0 = (l_graphicsFeature = jgetf_IMAGE_ROTATION_ON_THE_FLY(l_graphicsFeatureFactory))
        EndIf
        If jt_0 Then
        ElseIf (l_graphicsFeature = jgetf_SPRITE_FULL_GRAPHICS(l_graphicsFeatureFactory)) Then
            jm_append_1__hS(l_stringBuffer, GameGraphicsResourceUtil__uget_SPRITE(this))
            If (jexc <> 0) Then
                Return 0
            EndIf
        ElseIf (l_graphicsFeature = jgetf_SPRITE_QUARTER_ROTATION_GRAPHICS(l_graphicsFeatureFactory)) Then
            jm_append_1__hS(l_stringBuffer, GameGraphicsResourceUtil__uget_QUARTER(this))
            If (jexc <> 0) Then
                Return 0
            EndIf
            jm_append_1__hS(l_stringBuffer, GameGraphicsResourceUtil__uget_SPRITE(this))
            If (jexc <> 0) Then
                Return 0
            EndIf
        Else
            jthrow(Exception__new_1(jr_str(jls_ed5693ec5be634c5)))
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
    ElseIf (jm_isAnyThreed_0(OpenGLFeatureUtil__s_getInstance_0()) <> 0) Then
        jm_append_1__hS(l_stringBuffer, jgetf_OBJ_MODEL(CanvasStrings__s_getInstance_0()))
        If (jexc <> 0) Then
            Return 0
        EndIf
    Else
        jthrow(Exception__new_1(jr_str(jls_fb88434c09ad61d4)))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return jm_toString_0(l_stringBuffer)
    Return 0
    Return 0
End Function
Function GameGraphicsResourceUtil__m_getName_0%(this%)
    Return GameGraphicsResourceUtil__uget_name(this)
    Return 0
    Return 0
End Function
; jstr jls_153e2ecb2a60dc4e "_quarter"
; jstr jls_83e1cf3a1ff7c435 "_sprite"
; jstr jls_ed5693ec5be634c5 "None/Unknown Sub Image Resource Type Specified"
; jstr jls_fb88434c09ad61d4 "None/Unknown Main Image Resource Type Specified"

