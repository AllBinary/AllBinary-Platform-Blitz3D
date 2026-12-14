; jpackage org.allbinary.animation
; jclass SVGAsJSONSimpleLoader extends Object
; jfield SVGAsJSONSimpleLoader graphicsStrings shapeTypeFactory KEY_SVG KEY_X1 KEY_Y1 KEY_X2 KEY_Y2 KEY_CX KEY_CY KEY_R KEY_X KEY_Y ERROR_PARSE_SVG_JSON ERROR_MISSING_KEY_PREFIX ERROR_INVALID_NUMBER_PREFIX ERROR_EXPECTED_OBJECT_PREFIX EMPTY_POINTS SHAPE_SEPARATOR CIRCLE_SEGMENTS
Global SVGAsJSONSimpleLoader__sinit% = 0
Global SVGAsJSONSimpleLoader__sv_instance% = 0
Function SVGAsJSONSimpleLoader__sget_instance%()
    SVGAsJSONSimpleLoader__clinit()
    Return SVGAsJSONSimpleLoader__sv_instance
    Return 0
End Function
Function SVGAsJSONSimpleLoader__sset_instance%(v%)
    SVGAsJSONSimpleLoader__clinit()
    SVGAsJSONSimpleLoader__sv_instance = v
    Return v
    Return 0
End Function
Function SVGAsJSONSimpleLoader__clinit%()
    If (SVGAsJSONSimpleLoader__sinit <> 0) Then
        Return 0
    EndIf
    SVGAsJSONSimpleLoader__sinit = 1
    Object__clinit()
    SVGAsJSONSimpleLoader__sv_instance = SVGAsJSONSimpleLoader__new_0()
    Return 0
    Return 0
End Function
Function SVGAsJSONSimpleLoader__initFields%(this%)
    Local jt_0%, jt_1%
    SVGAsJSONSimpleLoader__uset_graphicsStrings(this, GraphicsStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    SVGAsJSONSimpleLoader__uset_shapeTypeFactory(this, ShapeTypeFactory__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    SVGAsJSONSimpleLoader__uset_KEY_SVG(this, jr_str(jls_ae8eb96df05e788a))
    If (jexc <> 0) Then
        Return 0
    EndIf
    SVGAsJSONSimpleLoader__uset_KEY_X1(this, jr_str(jls_6dbf9ac2da09ee1d))
    If (jexc <> 0) Then
        Return 0
    EndIf
    SVGAsJSONSimpleLoader__uset_KEY_Y1(this, jr_str(jls_29361885c98c7f19))
    If (jexc <> 0) Then
        Return 0
    EndIf
    SVGAsJSONSimpleLoader__uset_KEY_X2(this, jr_str(jls_8e683187a00e5d46))
    If (jexc <> 0) Then
        Return 0
    EndIf
    SVGAsJSONSimpleLoader__uset_KEY_Y2(this, jr_str(jls_0124aa72fbb44a3a))
    If (jexc <> 0) Then
        Return 0
    EndIf
    SVGAsJSONSimpleLoader__uset_KEY_CX(this, jr_str(jls_0bdff8095c8bf1b3))
    If (jexc <> 0) Then
        Return 0
    EndIf
    SVGAsJSONSimpleLoader__uset_KEY_CY(this, jr_str(jls_471c1f3fc1dd7bb8))
    If (jexc <> 0) Then
        Return 0
    EndIf
    SVGAsJSONSimpleLoader__uset_KEY_R(this, jr_str(jls_4b43b0aee35624cd))
    If (jexc <> 0) Then
        Return 0
    EndIf
    SVGAsJSONSimpleLoader__uset_KEY_X(this, jgetf_X(PositionStrings__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    SVGAsJSONSimpleLoader__uset_KEY_Y(this, jgetf_Y(PositionStrings__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    SVGAsJSONSimpleLoader__uset_ERROR_PARSE_SVG_JSON(this, jr_str(jls_16f4929bd5433ddb))
    If (jexc <> 0) Then
        Return 0
    EndIf
    SVGAsJSONSimpleLoader__uset_ERROR_MISSING_KEY_PREFIX(this, jr_str(jls_f134f415c7e02e3f))
    If (jexc <> 0) Then
        Return 0
    EndIf
    SVGAsJSONSimpleLoader__uset_ERROR_INVALID_NUMBER_PREFIX(this, jr_str(jls_1d4c9d42a336bb52))
    If (jexc <> 0) Then
        Return 0
    EndIf
    SVGAsJSONSimpleLoader__uset_ERROR_EXPECTED_OBJECT_PREFIX(this, jr_str(jls_3539ae50c1740f31))
    If (jexc <> 0) Then
        Return 0
    EndIf
    SVGAsJSONSimpleLoader__uset_EMPTY_POINTS(this, PrimitiveIntUtil__s_getTwoDimensionalArrayInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jt_1 = this
    jt_0 = jr_newArray(2)
    jr_aput(jt_0, 0, 1000)
    jr_aput(jt_0, 1, 1000)
    SVGAsJSONSimpleLoader__uset_SHAPE_SEPARATOR(jt_1, jt_0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    SVGAsJSONSimpleLoader__uset_CIRCLE_SEGMENTS(this, 16)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function SVGAsJSONSimpleLoader__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return SVGAsJSONSimpleLoader__initFields(this)
    Return 0
End Function
Function SVGAsJSONSimpleLoader__new_0%()
    Local this%
    SVGAsJSONSimpleLoader__clinit()
    this = jnew(jcid_SVGAsJSONSimpleLoader, jsize_SVGAsJSONSimpleLoader)
    SVGAsJSONSimpleLoader__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function SVGAsJSONSimpleLoader__s_getInstance_0%()
    SVGAsJSONSimpleLoader__clinit()
    Return SVGAsJSONSimpleLoader__sget_instance()
    Return 0
    Return 0
End Function
Function SVGAsJSONSimpleLoader__m_load_1__pS%(this%, p_svgAsJson%)
    Local l_svgAsJson%, l_root%, l_svgValue%, jt_0%, l_svg%, l_pointVector%, l_objectArray%
    Local l_size%, l_index%, jfirst_N71140%, l_key%, l_value%, jt_1%, jt_2%, l_e%
    l_svgAsJson = p_svgAsJson
    If (l_svgAsJson = 0) Then
        Return SVGAsJSONSimpleLoader__uget_EMPTY_POINTS(this)
    EndIf
    Repeat
        l_root = JSONObject__new_1(l_svgAsJson)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_svgValue = jm_opt_1__hS(l_root, SVGAsJSONSimpleLoader__uget_KEY_SVG(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        If (l_svgValue = 0) Then
            jt_0 = l_root
        Else
            jt_0 = jm_asObject_2__hOS__xAny_String(this, l_svgValue, SVGAsJSONSimpleLoader__uget_KEY_SVG(this))
        EndIf
        l_svg = jt_0
        If (jexc <> 0) Then
            Exit
        EndIf
        l_pointVector = BasicArrayListD__new_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        l_objectArray = jm_keysAsArray_0(l_svg)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_size = jr_alen(l_objectArray)
        l_index = 0
        jfirst_N71140 = 1
        Repeat
            If (Not jfirst_N71140) Then
                l_index = (l_index + 1)
            EndIf
            jfirst_N71140 = 0
            If (Not (l_index < l_size)) Then
                Exit
            EndIf
            l_key = jr_aget(l_objectArray, l_index)
            If (jexc <> 0) Then
                Exit
            EndIf
            l_value = jm_opt_1__hS(l_svg, l_key)
            If (jexc <> 0) Then
                Exit
            EndIf
            If (jm_equals_1__hS(jgetf_KEY_LINE(SVGAsJSONSimpleLoader__uget_shapeTypeFactory(this)), l_key) <> 0) Then
                jm_addShapes_3__hOOU(this, l_pointVector, l_value, jgetf_LINE(SVGAsJSONSimpleLoader__uget_shapeTypeFactory(this)))
                If (jexc <> 0) Then
                    Exit
                EndIf
            ElseIf (jm_equals_1__hS(SVGAsJSONSimpleLoader__uget_shapeTypeFactory(this), l_key) <> 0) Then
                jm_addShapes_3__hOOU(this, l_pointVector, l_value, jgetf_CIRCLE(SVGAsJSONSimpleLoader__uget_shapeTypeFactory(this)))
                If (jexc <> 0) Then
                    Exit
                EndIf
            Else
                jt_1 = (jm_equals_1__hS(jgetf_KEY_RECT(SVGAsJSONSimpleLoader__uget_shapeTypeFactory(this)), l_key) <> 0)
                If Not jt_1 Then
                    jt_1 = (jm_equals_1__hS(jgetf_KEY_RECTANGLE(SVGAsJSONSimpleLoader__uget_shapeTypeFactory(this)), l_key) <> 0)
                EndIf
                If jt_1 Then
                    jm_addShapes_3__hOOU(this, l_pointVector, l_value, jgetf_RECTANGLE(SVGAsJSONSimpleLoader__uget_shapeTypeFactory(this)))
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                EndIf
            EndIf
        Forever
        If (jexc <> 0) Then
            Exit
        EndIf
        Return jm_toPoints_1__hO__xBasicArrayList(this, l_pointVector)
        Exit
    Forever
    jt_2 = (jexc <> 0)
    If jt_2 Then
        jt_2 = (jr_catch(jcid_JSONException))
    EndIf
    If jt_2 Then
        l_e = jexc
        jexc = 0
        jthrow(IllegalArgumentException__new_2(SVGAsJSONSimpleLoader__uget_ERROR_PARSE_SVG_JSON(this), l_e))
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
Function SVGAsJSONSimpleLoader__m_addShapes_3__pOOO%(this%, p_pointVector%, p_value%, p_shapeType%)
    Local l_pointVector%, l_value%, l_shapeType%, l_array%, l_size%, l_index%, jfirst_N72035%
    l_pointVector = p_pointVector
    l_value = p_value
    l_shapeType = p_shapeType
    If jisa(jclass(l_value), jcid_JSONArray) Then
        l_array = l_value
        l_size = jm_length_0(l_array)
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_index = 0
        jfirst_N72035 = 1
        Repeat
            If (Not jfirst_N72035) Then
                l_index = (l_index + 1)
            EndIf
            jfirst_N72035 = 0
            If (Not (l_index < l_size)) Then
                Exit
            EndIf
            jm_addShape_3__hOUO(this, l_pointVector, jm_opt_1__hI(l_array, l_index), l_shapeType)
            If (jexc <> 0) Then
                Exit
            EndIf
        Forever
        If (jexc <> 0) Then
            Return 0
        EndIf
    Else
        jm_addShape_3__hOOO__xBasicArrayList_Any_ShapeType(this, l_pointVector, l_value, l_shapeType)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function SVGAsJSONSimpleLoader__m_addShape_3__pOOO%(this%, p_pointVector%, p_value%, p_shapeType%)
    Local l_pointVector%, l_value%, l_shapeType%, l_shape%
    l_pointVector = p_pointVector
    l_value = p_value
    l_shapeType = p_shapeType
    l_shape = jm_asObject_2__hOS__xAny_String(this, l_value, jm_getName_0(l_shapeType))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_shapeType = jgetf_LINE(SVGAsJSONSimpleLoader__uget_shapeTypeFactory(this))) Then
        jm_addLine_2__hOO__xBasicArrayList_JSONObject(this, l_pointVector, l_shape)
        If (jexc <> 0) Then
            Return 0
        EndIf
    ElseIf (l_shapeType = jgetf_CIRCLE(SVGAsJSONSimpleLoader__uget_shapeTypeFactory(this))) Then
        jm_addCircle_2__hOO__xBasicArrayList_JSONObject(this, l_pointVector, l_shape)
        If (jexc <> 0) Then
            Return 0
        EndIf
    Else
        jm_addRectangle_2__hOO__xBasicArrayList_JSONObject(this, l_pointVector, l_shape)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function SVGAsJSONSimpleLoader__m_addLine_2__pOO%(this%, p_pointVector%, p_line%)
    Local l_pointVector%, l_line%
    l_pointVector = p_pointVector
    l_line = p_line
    jm_addPoint_3__hOII__xBasicArrayList_int_int(this, l_pointVector, jm_readInt_2__hOS__xJSONObject_String(this, l_line, SVGAsJSONSimpleLoader__uget_KEY_X1(this)), jm_readInt_2__hOS__xJSONObject_String(this, l_line, SVGAsJSONSimpleLoader__uget_KEY_Y1(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_addPoint_3__hOII__xBasicArrayList_int_int(this, l_pointVector, jm_readInt_2__hOS__xJSONObject_String(this, l_line, SVGAsJSONSimpleLoader__uget_KEY_X2(this)), jm_readInt_2__hOS__xJSONObject_String(this, l_line, SVGAsJSONSimpleLoader__uget_KEY_Y2(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_addSeparator_1__hO__xBasicArrayList(this, l_pointVector)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function SVGAsJSONSimpleLoader__m_addCircle_2__pOO%(this%, p_pointVector%, p_circle%)
    Local l_pointVector%, l_circle%, l_cx%, l_cy%, l_radius%, l_index%, jfirst_N73127%, l_angle%
    Local l_x%, l_y%
    l_pointVector = p_pointVector
    l_circle = p_circle
    l_cx = jm_readInt_2__hOS__xJSONObject_String(this, l_circle, SVGAsJSONSimpleLoader__uget_KEY_CX(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_cy = jm_readInt_2__hOS__xJSONObject_String(this, l_circle, SVGAsJSONSimpleLoader__uget_KEY_CY(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_radius = jm_readInt_2__hOS__xJSONObject_String(this, l_circle, SVGAsJSONSimpleLoader__uget_KEY_R(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = 0
    jfirst_N73127 = 1
    Repeat
        If (Not jfirst_N73127) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N73127 = 0
        If (Not (l_index <= SVGAsJSONSimpleLoader__uget_CIRCLE_SEGMENTS(this))) Then
            Exit
        EndIf
        l_angle = jd((jf((jd((jf(jd((jf(Math__sget_PI()) * jf(1073741824)))) * jf(jl2d(l_index)))))) / jf(jl2d(SVGAsJSONSimpleLoader__uget_CIRCLE_SEGMENTS(this)))))
        l_x = Math__s_round_1(jd((jf(jl2d(l_cx)) + jf((jd((jf(Math__s_cos_1(l_angle)) * jf(jl2d(l_radius)))))))))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_y = Math__s_round_1(jd((jf(jl2d(l_cy)) + jf((jd((jf(Math__s_sin_1(l_angle)) * jf(jl2d(l_radius)))))))))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_addPoint_3__hOII__xBasicArrayList_int_int(this, l_pointVector, l_x, l_y)
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_addSeparator_1__hO__xBasicArrayList(this, l_pointVector)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function SVGAsJSONSimpleLoader__m_addRectangle_2__pOO%(this%, p_pointVector%, p_rectangle%)
    Local l_pointVector%, l_rectangle%, l_x%, l_y%, l_width%, l_height%
    l_pointVector = p_pointVector
    l_rectangle = p_rectangle
    l_x = jm_readInt_3__hOSI__xJSONObject_String_int(this, l_rectangle, SVGAsJSONSimpleLoader__uget_KEY_X(this), 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_y = jm_readInt_3__hOSI__xJSONObject_String_int(this, l_rectangle, SVGAsJSONSimpleLoader__uget_KEY_Y(this), 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_width = jm_readInt_2__hOS__xJSONObject_String(this, l_rectangle, jgetf_WIDTH(SVGAsJSONSimpleLoader__uget_graphicsStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_height = jm_readInt_2__hOS__xJSONObject_String(this, l_rectangle, jgetf_HEIGHT(SVGAsJSONSimpleLoader__uget_graphicsStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_addPoint_3__hOII__xBasicArrayList_int_int(this, l_pointVector, l_x, l_y)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_addPoint_3__hOII__xBasicArrayList_int_int(this, l_pointVector, (l_x + l_width), l_y)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_addPoint_3__hOII__xBasicArrayList_int_int(this, l_pointVector, (l_x + l_width), (l_y + l_height))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_addPoint_3__hOII__xBasicArrayList_int_int(this, l_pointVector, l_x, (l_y + l_height))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_addPoint_3__hOII__xBasicArrayList_int_int(this, l_pointVector, l_x, l_y)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_addSeparator_1__hO__xBasicArrayList(this, l_pointVector)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function SVGAsJSONSimpleLoader__m_addPoint_3__pOII%(this%, p_pointVector%, p_x%, p_y%)
    Local l_pointVector%, l_x%, l_y%, jt_0%, jt_1%
    l_pointVector = p_pointVector
    l_x = p_x
    l_y = p_y
    jt_1 = l_pointVector
    jt_0 = jr_newArray(2)
    jr_aput(jt_0, 0, l_x)
    jr_aput(jt_0, 1, l_y)
    jm_add_1__hA__xintA(jt_1, jt_0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function SVGAsJSONSimpleLoader__m_addSeparator_1__pO%(this%, p_pointVector%)
    Local l_pointVector%, jt_0%, jt_1%
    l_pointVector = p_pointVector
    jt_1 = l_pointVector
    jt_0 = jr_newArray(2)
    jr_aput(jt_0, 0, jr_aget(SVGAsJSONSimpleLoader__uget_SHAPE_SEPARATOR(this), 0))
    jr_aput(jt_0, 1, jr_aget(SVGAsJSONSimpleLoader__uget_SHAPE_SEPARATOR(this), 1))
    jm_add_1__hA__xintA(jt_1, jt_0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function SVGAsJSONSimpleLoader__m_readInt_2__pOS%(this%, p_anyType%, p_key%)
    Local l_anyType%, l_key%, l_value%
    l_anyType = p_anyType
    l_key = p_key
    l_value = jm_get_1__hS(l_anyType, l_key)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_value = 0) Then
        jthrow(IllegalArgumentException__new_1(jr_concat(SVGAsJSONSimpleLoader__uget_ERROR_MISSING_KEY_PREFIX(this), l_key)))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return jm_toInt_2__hOS__xAny_String(this, l_value, l_key)
    Return 0
    Return 0
End Function
Function SVGAsJSONSimpleLoader__m_readInt_3__pOSI%(this%, p_anyType%, p_key%, p_defaultValue%)
    Local l_anyType%, l_key%, l_defaultValue%, l_value%, jt_0%, l_e%
    l_anyType = p_anyType
    l_key = p_key
    l_defaultValue = p_defaultValue
    Repeat
        If (jm_has_1__hS(l_anyType, l_key) <> 0) Then
            l_value = jm_get_1__hS(l_anyType, l_key)
            If (jexc <> 0) Then
                Exit
            EndIf
            Return jm_toInt_2__hOS__xAny_String(this, l_value, l_key)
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
        jm_printStackTrace_0(l_e)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_defaultValue
    Return 0
    Return 0
End Function
Function SVGAsJSONSimpleLoader__m_toInt_2__pOS%(this%, p_value%, p_key%)
    Local l_value%, l_key%
    l_value = p_value
    l_key = p_key
    If jisa(jclass(l_value), jcid_Number) Then
        Return Math__s_round_1(jm_doubleValue_0((l_value)))
    EndIf
    If jisa(jclass(l_value), jcid_String) Then
        Return Math__s_round_1(Double__s_parseDouble_1__hO__xString(l_value))
    EndIf
    jthrow(IllegalArgumentException__new_1(jr_concat(SVGAsJSONSimpleLoader__uget_ERROR_INVALID_NUMBER_PREFIX(this), l_key)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function SVGAsJSONSimpleLoader__m_asObject_2__pOS%(this%, p_value%, p_name%)
    Local l_value%, l_name%
    l_value = p_value
    l_name = p_name
    If jisa(jclass(l_value), jcid_JSONObject) Then
        Return l_value
    EndIf
    jthrow(IllegalArgumentException__new_1(jr_concat(SVGAsJSONSimpleLoader__uget_ERROR_EXPECTED_OBJECT_PREFIX(this), l_name)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function SVGAsJSONSimpleLoader__m_toPoints_1__pO%(this%, p_pointVector%)
    Local l_pointVector%, l_points%, l_index%, jfirst_N75757%, l_point%
    l_pointVector = p_pointVector
    If (jm_size_0(l_pointVector) = 0) Then
        Return SVGAsJSONSimpleLoader__uget_EMPTY_POINTS(this)
    EndIf
    l_points = jr_newArray2(jm_size_0(l_pointVector), 2)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = 0
    jfirst_N75757 = 1
    Repeat
        If (Not jfirst_N75757) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N75757 = 0
        If (Not (l_index < jm_size_0(l_pointVector))) Then
            Exit
        EndIf
        l_point = jm_get_1__hI(l_pointVector, l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        jr_aset(l_points, l_index, l_point)
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_points
    Return 0
    Return 0
End Function
Function SVGAsJSONSimpleLoader__s_main_1__pA%(p_args%)
    Local l_args%, l_svgAsJson%, l_points%, l_stringBuilder%, l_size%, l_index%, jfirst_N76316%
    Local l_size2%, l_index2%, jfirst_N76382%
    SVGAsJSONSimpleLoader__clinit()
    l_args = p_args
    l_svgAsJson = jr_concat(jr_concat(jr_concat(jr_concat(jr_concat(jr_concat(jr_concat(jr_concat(jr_concat(jr_str(jls_3cf43a2813aedc9b), jr_str(jls_fc34eddafc717a0b)), jr_str(jls_cfdec9663c68526f)), jr_str(jls_b2c4b9ace47af99f)), jr_str(jls_026a98dc5d9092a3)), jr_str(jls_96543a046db70112)), jr_str(jls_21f53a14ead3d8d1)), jr_str(jls_da3b239ad9a693ee)), jr_str(jls_8286bd7d3962b55b)), jr_str(jls_573b3a0bed59205d))
    l_points = jm_load_1__hS(SVGAsJSONSimpleLoader__s_getInstance_0(), l_svgAsJson)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_stringBuilder = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_size = jr_alen(l_points)
    l_index = 0
    jfirst_N76316 = 1
    Repeat
        If (Not jfirst_N76316) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N76316 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        l_size2 = jr_alen(jr_aget(l_points, l_index))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_index2 = 0
        jfirst_N76382 = 1
        Repeat
            If (Not jfirst_N76382) Then
                l_index2 = (l_index2 + 1)
            EndIf
            jfirst_N76382 = 0
            If (Not (l_index2 < l_size2)) Then
                Exit
            EndIf
            jm_appendint_1__hU(l_stringBuilder, jr_aget(jr_aget(l_points, l_index), l_index2))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_append_1__hS(l_stringBuilder, jgetf_COMMA(CommonSeps__s_getInstance_0()))
            If (jexc <> 0) Then
                Exit
            EndIf
        Forever
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    jr_println(jm_toString_0(l_stringBuilder))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_0124aa72fbb44a3a "y2"
; jstr jls_026a98dc5d9092a3 "        ~0022height~0022: 20~000A"
; jstr jls_0bdff8095c8bf1b3 "cx"
; jstr jls_16f4929bd5433ddb "Unable to parse SVG JSON"
; jstr jls_1d4c9d42a336bb52 "Invalid number for key: "
; jstr jls_21f53a14ead3d8d1 "    ~0022xmlns~0022: ~0022http://www.w3.org/2000/svg~0022,~000A"
; jstr jls_29361885c98c7f19 "y1"
; jstr jls_3539ae50c1740f31 "Expected object for: "
; jstr jls_3cf43a2813aedc9b "{~0022svg~0022: {~000A"
; jstr jls_471c1f3fc1dd7bb8 "cy"
; jstr jls_4b43b0aee35624cd "r"
; jstr jls_573b3a0bed59205d "}}~000A"
; jstr jls_6dbf9ac2da09ee1d "x1"
; jstr jls_8286bd7d3962b55b "    ~0022height~0022: 20~000A"
; jstr jls_8e683187a00e5d46 "x2"
; jstr jls_96543a046db70112 "    },~000A"
; jstr jls_ae8eb96df05e788a "svg"
; jstr jls_b2c4b9ace47af99f "        ~0022fill~0022: ~0022#008c00~0022,~000A"
; jstr jls_cfdec9663c68526f "        ~0022width~0022: 20,~000A"
; jstr jls_da3b239ad9a693ee "    ~0022width~0022: 20,~000A"
; jstr jls_f134f415c7e02e3f "Missing key: "
; jstr jls_fc34eddafc717a0b "    ~0022rect~0022: {~000A"

