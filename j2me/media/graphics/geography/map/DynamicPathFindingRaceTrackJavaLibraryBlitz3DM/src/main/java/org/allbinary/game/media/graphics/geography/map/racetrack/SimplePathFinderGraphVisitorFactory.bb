; jpackage org.allbinary.game.media.graphics.geography.map.racetrack
; jclass SimplePathFinderGraphVisitorFactory extends PathFinderGraphVisitorFactoryBase
; jfield SimplePathFinderGraphVisitorFactory edgeMinimum minPathWeight maxPathWeight
Global SimplePathFinderGraphVisitorFactory__sinit% = 0
Function SimplePathFinderGraphVisitorFactory__clinit%()
    If (SimplePathFinderGraphVisitorFactory__sinit <> 0) Then
        Return 0
    EndIf
    SimplePathFinderGraphVisitorFactory__sinit = 1
    PathFinderGraphVisitorFactoryBase__clinit()
    Return 0
    Return 0
End Function
Function SimplePathFinderGraphVisitorFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function SimplePathFinderGraphVisitorFactory__init_3%(this%, p_edgeMinimum%, p_minPathWeight%, p_maxPathWeight%)
    Local l_edgeMinimum%, l_minPathWeight%, l_maxPathWeight%
    l_edgeMinimum = p_edgeMinimum
    l_minPathWeight = p_minPathWeight
    l_maxPathWeight = p_maxPathWeight
    PathFinderGraphVisitorFactoryBase__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    SimplePathFinderGraphVisitorFactory__initFields(this)
    SimplePathFinderGraphVisitorFactory__uset_edgeMinimum(this, l_edgeMinimum)
    SimplePathFinderGraphVisitorFactory__uset_minPathWeight(this, l_minPathWeight)
    SimplePathFinderGraphVisitorFactory__uset_maxPathWeight(this, l_maxPathWeight)
    Return 0
    Return 0
End Function
Function SimplePathFinderGraphVisitorFactory__new_3%(p_edgeMinimum%, p_minPathWeight%, p_maxPathWeight%)
    Local this%
    SimplePathFinderGraphVisitorFactory__clinit()
    this = jnew(jcid_SimplePathFinderGraphVisitorFactory, jsize_SimplePathFinderGraphVisitorFactory)
    SimplePathFinderGraphVisitorFactory__init_3(this, p_edgeMinimum, p_minPathWeight, p_maxPathWeight)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function SimplePathFinderGraphVisitorFactory__m_getInstance_1__pO%(this%, p_geographicMapInterface%)
    Local l_geographicMapInterface%
    l_geographicMapInterface = p_geographicMapInterface
    Return BasePathFinderGraphVisitor__new_4(l_geographicMapInterface, SimplePathFinderGraphVisitorFactory__uget_edgeMinimum(this), SimplePathFinderGraphVisitorFactory__uget_minPathWeight(this), SimplePathFinderGraphVisitorFactory__uget_maxPathWeight(this))
    Return 0
    Return 0
End Function

