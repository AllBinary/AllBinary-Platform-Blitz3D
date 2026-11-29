; jpackage org.allbinary.game.layer.building
; jclass BuildingInfoHudPaintable extends SelectionHudPaintable
; jfield BuildingInfoHudPaintable logUtil HEALTH productivityHud efficiencyHud healthHud maxHealthHud rtsLayer currentHealth
Global BuildingInfoHudPaintable__sinit% = 0
Global BuildingInfoHudPaintable__sv_instance% = 0
Function BuildingInfoHudPaintable__sget_instance%()
    BuildingInfoHudPaintable__clinit()
    Return BuildingInfoHudPaintable__sv_instance
    Return 0
End Function
Function BuildingInfoHudPaintable__sset_instance%(v%)
    BuildingInfoHudPaintable__clinit()
    BuildingInfoHudPaintable__sv_instance = v
    Return v
    Return 0
End Function
Function BuildingInfoHudPaintable__clinit%()
    If (BuildingInfoHudPaintable__sinit <> 0) Then
        Return 0
    EndIf
    BuildingInfoHudPaintable__sinit = 1
    SelectionHudPaintable__clinit()
    BuildingInfoHudPaintable__sv_instance = BuildingInfoHudPaintable__new_0()
    Return 0
    Return 0
End Function
Function BuildingInfoHudPaintable__initFields%(this%)
    BuildingInfoHudPaintable__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    BuildingInfoHudPaintable__uset_HEALTH(this, jr_str(jls_72fd57cacb416002))
    If (jexc <> 0) Then
        Return 0
    EndIf
    BuildingInfoHudPaintable__uset_rtsLayer(this, NullPathFindingLayer__sget_NULL_PATH_FINDING_LAYER())
    If (jexc <> 0) Then
        Return 0
    EndIf
    BuildingInfoHudPaintable__uset_currentHealth(this, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BuildingInfoHudPaintable__s_getInstance_0%()
    BuildingInfoHudPaintable__clinit()
    Return BuildingInfoHudPaintable__sget_instance()
    Return 0
    Return 0
End Function
Function BuildingInfoHudPaintable__init_0%(this%)
    Local l_numberStringHudFactory%, l_productivityHud%, l_efficiencyHud%, l_healthHud%, l_maxHealthHud%
    Local l_basicHudFactory%, l_basicColor%, l_textX%, l_y%, jt_0%, l_e%, l_commonStrings%
    SelectionHudPaintable__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    BuildingInfoHudPaintable__initFields(this)
    l_numberStringHudFactory = NumberStringHudFactory__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_productivityHud = jgetf_NULL_NUMBER_STRING_HUD(l_numberStringHudFactory)
    l_efficiencyHud = jgetf_NULL_NUMBER_STRING_HUD(l_numberStringHudFactory)
    l_healthHud = jgetf_NULL_NUMBER_STRING_HUD(l_numberStringHudFactory)
    l_maxHealthHud = jgetf_NULL_NUMBER_STRING_HUD(l_numberStringHudFactory)
    Repeat
        l_basicHudFactory = BasicHudFactory__s_getInstance_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        l_basicColor = jm_getBasicColorP_0(this)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_textX = BuildingInfoHudPaintable__uget_textX(this)
        l_y = BuildingInfoHudPaintable__uget_y(this)
        l_productivityHud = BuildingNumberHud__new_9(jr_str(jls_1654773828afde37), 999, l_basicHudFactory, l_basicColor, l_textX, l_y, 1, 0, 1)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_efficiencyHud = BuildingNumberHud__new_9(jr_str(jls_3baf2d029c85e44c), 999, l_basicHudFactory, l_basicColor, l_textX, l_y, 2, 0, 0)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_healthHud = BuildingNumberHud__new_9(BuildingInfoHudPaintable__uget_HEALTH(this), 99999, l_basicHudFactory, l_basicColor, l_textX, l_y, 3, 0, 1)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_maxHealthHud = BuildingNumberHud__new_9(jr_str(jls_dfba2c744e38c73a), 99999, l_basicHudFactory, l_basicColor, l_textX, l_y, 3, (jm_length_0(BuildingInfoHudPaintable__uget_HEALTH(this)) + 1), 0)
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
        jm_put_4__hSOSU(BuildingInfoHudPaintable__uget_logUtil(this), jgetf_EXCEPTION(l_commonStrings), this, jgetf_CONSTRUCTOR(l_commonStrings), l_e)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    BuildingInfoHudPaintable__uset_productivityHud(this, l_productivityHud)
    BuildingInfoHudPaintable__uset_efficiencyHud(this, l_efficiencyHud)
    BuildingInfoHudPaintable__uset_healthHud(this, l_healthHud)
    BuildingInfoHudPaintable__uset_maxHealthHud(this, l_maxHealthHud)
    Return 0
    Return 0
End Function
Function BuildingInfoHudPaintable__new_0%()
    Local this%
    BuildingInfoHudPaintable__clinit()
    this = jnew(jcid_BuildingInfoHudPaintable, jsize_BuildingInfoHudPaintable)
    BuildingInfoHudPaintable__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function BuildingInfoHudPaintable__m_updateMeasurement_1__pO%(this%, p_graphics%)
    Local l_graphics%, l_font%, l_totalLength%
    l_graphics = p_graphics
    l_font = jm_getFont_0(l_graphics)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_totalLength = (jm_length_0(BuildingInfoHudPaintable__uget_HEALTH(this)) + jm_getTotalDigits_1__hI(MathUtil__s_getInstance_0(), BuildingInfoHudPaintable__uget_currentHealth(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setX_1__hU(BuildingInfoHudPaintable__uget_maxHealthHud(this), (BuildingInfoHudPaintable__uget_textX(this) + MyFontProcessor__s_defaultStringWidth_2__hOI(l_font, l_totalLength)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    BuildingInfoHudPaintable__uset_myFontProcessor(this, MyFontProcessor__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BuildingInfoHudPaintable__m_setBasicColorP_1__pO%(this%, p_basicColor%)
    Local l_basicColor%
    l_basicColor = p_basicColor
    SelectionHudPaintable__m_setBasicColorP_1__hO(this, l_basicColor)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setBasicColorP_1__hO(BuildingInfoHudPaintable__uget_productivityHud(this), l_basicColor)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setBasicColorP_1__hO(BuildingInfoHudPaintable__uget_efficiencyHud(this), l_basicColor)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setBasicColorP_1__hO(BuildingInfoHudPaintable__uget_healthHud(this), l_basicColor)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setBasicColorP_1__hO(BuildingInfoHudPaintable__uget_maxHealthHud(this), l_basicColor)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BuildingInfoHudPaintable__m_paint_1__pO%(this%, p_graphics%)
    Local l_graphics%
    l_graphics = p_graphics
    SelectionHudPaintable__m_paint_1__hO(this, l_graphics)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_process_1__hO(BuildingInfoHudPaintable__uget_myFontProcessor(this), l_graphics)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_paint_1__hO(BuildingInfoHudPaintable__uget_productivityHud(this), l_graphics)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_paint_1__hO(BuildingInfoHudPaintable__uget_efficiencyHud(this), l_graphics)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_paint_1__hO(BuildingInfoHudPaintable__uget_healthHud(this), l_graphics)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_paint_1__hO(BuildingInfoHudPaintable__uget_maxHealthHud(this), l_graphics)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_paintXY_3__hOUU(jm_getAnimationInterface_0(this), l_graphics, BuildingInfoHudPaintable__uget_imageX(this), BuildingInfoHudPaintable__uget_y(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BuildingInfoHudPaintable__m_updateSelectionInfo_0%(this%)
    Local l_buildingLayer%
    l_buildingLayer = BuildingInfoHudPaintable__uget_rtsLayer(this)
    jm_setName_1__hS(this, jm_getName_0(l_buildingLayer))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setAnimationInterface_1__hU(this, jm_getVerticleBuildAnimationInterface_0(l_buildingLayer))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_set_1__hI(BuildingInfoHudPaintable__uget_productivityHud(this), jm_getProductivity_0(l_buildingLayer))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_set_1__hI(BuildingInfoHudPaintable__uget_efficiencyHud(this), jidiv(jm_getEfficiency_0(l_buildingLayer), 100))
    If (jexc <> 0) Then
        Return 0
    EndIf
    BuildingInfoHudPaintable__uset_currentHealth(this, jm_getHealth_0(jm_getHealthInterface_0(l_buildingLayer)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_set_1__hI(BuildingInfoHudPaintable__uget_healthHud(this), BuildingInfoHudPaintable__uget_currentHealth(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    BuildingInfoHudPaintable__uset_myFontProcessor(this, BuildingInfoHudPaintable__uget_updateMyFontProcessor(this))
    jm_set_1__hI(BuildingInfoHudPaintable__uget_maxHealthHud(this), jm_getMaxHealth_0(jm_getHealthInterface_0(l_buildingLayer)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BuildingInfoHudPaintable__m_setRtsLayer_1__pO%(this%, p_rtsLayer%)
    Local l_rtsLayer%
    l_rtsLayer = p_rtsLayer
    BuildingInfoHudPaintable__uset_rtsLayer(this, l_rtsLayer)
    Return 0
    Return 0
End Function
; jclass BuildingNumberHud extends SelectionHudPaintable
; jfield BuildingNumberHud baseTextX baseY row prefixLength positionBeforeMeasurement
; jouter BuildingNumberHud BuildingInfoHudPaintable
Global BuildingNumberHud__sinit% = 0
Function BuildingNumberHud__clinit%()
    If (BuildingNumberHud__sinit <> 0) Then
        Return 0
    EndIf
    BuildingNumberHud__sinit = 1
    SelectionHudPaintable__clinit()
    Return 0
    Return 0
End Function
Function BuildingNumberHud__initFields%(this%)
    Return 0
    Return 0
End Function
Function BuildingInfoHudPaintable__init_9%(this%, p_label%, p_maximum%, p_basicHudFactory%, p_basicColor%, p_baseTextX%, p_baseY%, p_row%, p_prefixLength%, p_positionBeforeMeasurement%)
    Local l_label%, l_maximum%, l_basicHudFactory%, l_basicColor%, l_baseTextX%, l_baseY%, l_row%
    Local l_prefixLength%, l_positionBeforeMeasurement%
    l_label = p_label
    l_maximum = p_maximum
    l_basicHudFactory = p_basicHudFactory
    l_basicColor = p_basicColor
    l_baseTextX = p_baseTextX
    l_baseY = p_baseY
    l_row = p_row
    l_prefixLength = p_prefixLength
    l_positionBeforeMeasurement = p_positionBeforeMeasurement
    SelectionHudPaintable__init_6(this, l_label, l_maximum, jgetf_ABSOLUTE(l_basicHudFactory), jgetf_HORIZONTAL(l_basicHudFactory), 0, l_basicColor)
    If (jexc <> 0) Then
        Return 0
    EndIf
    BuildingInfoHudPaintable__initFields(this)
    BuildingInfoHudPaintable__uset_baseTextX(this, l_baseTextX)
    BuildingInfoHudPaintable__uset_baseY(this, l_baseY)
    BuildingInfoHudPaintable__uset_row(this, l_row)
    BuildingInfoHudPaintable__uset_prefixLength(this, l_prefixLength)
    BuildingInfoHudPaintable__uset_positionBeforeMeasurement(this, l_positionBeforeMeasurement)
    Return 0
    Return 0
End Function
Function BuildingInfoHudPaintable__new_9%(p_label%, p_maximum%, p_basicHudFactory%, p_basicColor%, p_baseTextX%, p_baseY%, p_row%, p_prefixLength%, p_positionBeforeMeasurement%)
    Local this%
    BuildingInfoHudPaintable__clinit()
    this = jnew(jcid_BuildingInfoHudPaintable, jsize_BuildingInfoHudPaintable)
    BuildingInfoHudPaintable__init_9(this, p_label, p_maximum, p_basicHudFactory, p_basicColor, p_baseTextX, p_baseY, p_row, p_prefixLength, p_positionBeforeMeasurement)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function BuildingInfoHudPaintable__m_updateMeasurement_1__pO%(this%, p_graphics%)
    Local l_graphics%, l_font%
    l_graphics = p_graphics
    If (BuildingInfoHudPaintable__uget_positionBeforeMeasurement(this) = 0) Then
        SelectionHudPaintable__m_updateMeasurement_1__hO(this, l_graphics)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    l_font = jm_getFont_0(l_graphics)
    If (jexc <> 0) Then
        Return 0
    EndIf
    BuildingInfoHudPaintable__uset_updateMaxWidth(this, (BuildingInfoHudPaintable__uget_baseTextX(this) + (BuildingInfoHudPaintable__uget_prefixLength(this) * jm_getHeight_0(l_font))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    BuildingInfoHudPaintable__uset_updateMaxHeight(this, (BuildingInfoHudPaintable__uget_baseY(this) + (BuildingInfoHudPaintable__uget_row(this) * jm_getHeight_0(l_font))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (BuildingInfoHudPaintable__uget_positionBeforeMeasurement(this) <> 0) Then
        SelectionHudPaintable__m_updateMeasurement_1__hO(this, l_graphics)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_1654773828afde37 "Productivity:"
; jstr jls_3baf2d029c85e44c "Efficiency:"
; jstr jls_72fd57cacb416002 "Health:"
; jstr jls_dfba2c744e38c73a "/ "

