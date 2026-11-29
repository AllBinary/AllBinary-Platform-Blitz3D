; jpackage org.allbinary.game.configuration.feature
; jclass GraphicsFeatureFactory extends Object
; jfield GraphicsFeatureFactory NONE TRANSPARENT_IMAGE_CREATION IMAGE_GRAPHICS IMAGE_ROTATION_ON_THE_FLY IMAGE_TO_ARRAY_GRAPHICS SPRITE_QUARTER_ROTATION_GRAPHICS SPRITE_FULL_GRAPHICS VECTOR_GRAPHICS VECTOR_TO_IMAGE_GRAPHICS
Global GraphicsFeatureFactory__sinit% = 0
Global GraphicsFeatureFactory__sv_instance% = 0
Function GraphicsFeatureFactory__sget_instance%()
    GraphicsFeatureFactory__clinit()
    Return GraphicsFeatureFactory__sv_instance
    Return 0
End Function
Function GraphicsFeatureFactory__sset_instance%(v%)
    GraphicsFeatureFactory__clinit()
    GraphicsFeatureFactory__sv_instance = v
    Return v
    Return 0
End Function
Function GraphicsFeatureFactory__clinit%()
    If (GraphicsFeatureFactory__sinit <> 0) Then
        Return 0
    EndIf
    GraphicsFeatureFactory__sinit = 1
    Object__clinit()
    GraphicsFeatureFactory__sv_instance = GraphicsFeatureFactory__new_0()
    Return 0
    Return 0
End Function
Function GraphicsFeatureFactory__initFields%(this%)
    GraphicsFeatureFactory__uset_NONE(this, GraphicsFeature__new_1(jgetf_NULL_STRING(StringUtil__s_getInstance_0())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    GraphicsFeatureFactory__uset_TRANSPARENT_IMAGE_CREATION(this, GraphicsFeature__new_1(jr_str(jls_91718ba671bf2911)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    GraphicsFeatureFactory__uset_IMAGE_GRAPHICS(this, GraphicsFeature__new_1(jr_str(jls_75014f8fa3dff257)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    GraphicsFeatureFactory__uset_IMAGE_ROTATION_ON_THE_FLY(this, GraphicsFeature__new_1(jr_str(jls_f9fe43baec56280f)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    GraphicsFeatureFactory__uset_IMAGE_TO_ARRAY_GRAPHICS(this, GraphicsFeature__new_1(jr_str(jls_c938f78043075f2f)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    GraphicsFeatureFactory__uset_SPRITE_QUARTER_ROTATION_GRAPHICS(this, GraphicsFeature__new_1(jr_str(jls_0f64c0b250aac056)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    GraphicsFeatureFactory__uset_SPRITE_FULL_GRAPHICS(this, GraphicsFeature__new_1(jr_str(jls_e1290c64294dadcc)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    GraphicsFeatureFactory__uset_VECTOR_GRAPHICS(this, GraphicsFeature__new_1(jr_str(jls_d8e55427607ab32e)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    GraphicsFeatureFactory__uset_VECTOR_TO_IMAGE_GRAPHICS(this, GraphicsFeature__new_1(jr_str(jls_05af0dbab496b0b9)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function GraphicsFeatureFactory__s_getInstance_0%()
    GraphicsFeatureFactory__clinit()
    Return GraphicsFeatureFactory__sget_instance()
    Return 0
    Return 0
End Function
Function GraphicsFeatureFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    GraphicsFeatureFactory__initFields(this)
    Return 0
    Return 0
End Function
Function GraphicsFeatureFactory__new_0%()
    Local this%
    GraphicsFeatureFactory__clinit()
    this = jnew(jcid_GraphicsFeatureFactory, jsize_GraphicsFeatureFactory)
    GraphicsFeatureFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
; jstr jls_05af0dbab496b0b9 "BasicArrayList To Image Graphics"
; jstr jls_0f64c0b250aac056 "Sprite Quarter Rotation Graphics"
; jstr jls_75014f8fa3dff257 "Image Graphics"
; jstr jls_91718ba671bf2911 "Transparent Image Creation"
; jstr jls_c938f78043075f2f "Image To Array Graphics"
; jstr jls_d8e55427607ab32e "BasicArrayList Graphics"
; jstr jls_e1290c64294dadcc "Sprite Full Rotation Graphics"
; jstr jls_f9fe43baec56280f "Image Rotated On The Fly"

