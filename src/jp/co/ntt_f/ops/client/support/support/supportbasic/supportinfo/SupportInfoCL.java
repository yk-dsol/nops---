package jp.co.ntt_f.ops.client.support.support.supportbasic.supportinfo;

// IV-V1-2-1 削除行
//import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
// IV-V1-2-1 削除開始
//import java.awt.Dimension;
//import java.awt.FlowLayout;
// IV-V1-2-1 削除終了
import java.awt.Font;
import java.awt.Point;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
// IV-V1-2-1 削除行
//import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
// IV-V1-2-1 削除行
//import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Timer;
import java.util.TimerTask;

import javax.swing.AbstractButton;
import javax.swing.BorderFactory;
import javax.swing.DefaultCellEditor;
import javax.swing.JButton;
import javax.swing.JCheckBox;
// IV-V1-2-1 削除行
//import javax.swing.JPanel;
import javax.swing.JScrollBar;
import javax.swing.SwingUtilities;
// IV-V1-2-1 追加開始
import javax.swing.border.BevelBorder;
import javax.swing.border.LineBorder;
import javax.swing.JScrollPane;
// IV-V1-2-1 追加終了
import javax.swing.event.PopupMenuEvent;
import javax.swing.event.PopupMenuListener;
import javax.swing.table.TableColumn;

import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
// IV-V1-2-1 追加行
import jp.co.ntt_f.ops.client.base.util.GraphicsUtil;
// CWK2-0067SP 追加開始
import jp.co.ntt_f.ops.base.services.control.AdhocConfigMap;
import jp.co.ntt_f.ops.base.services.control.AdhocConfigMapKeys;
// CWK2-0067SP 追加終了
import jp.co.ntt_f.ops.base.util.log.ErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
// v4-3-2追加行
import jp.co.ntt_f.ops.base.util.log.WarningLogHelper;
import jp.co.ntt_f.ops.base.util.misc.StringUtil;
import jp.co.ntt_f.ops.client.base.control.ClientCommonInfo;
import jp.co.ntt_f.ops.client.base.exception.ClientTimeoutException;
import jp.co.ntt_f.ops.client.base.exception.ConnectException;
import jp.co.ntt_f.ops.client.base.gui.AbstractFrame;
import jp.co.ntt_f.ops.client.base.gui.adapter.CloseButtonActionAdapter;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseButton;
// IV-V1-2-1 変更行
//import jp.co.ntt_f.ops.client.base.gui.widgets.BaseCellStyle;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseCellStyle;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseCheckBox;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseDialog;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseFocusTraversalPolicy;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseTableCheckBoxRenderer;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseLabel;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseMenuItem;
import jp.co.ntt_f.ops.client.base.gui.widgets.BasePanel;
import jp.co.ntt_f.ops.client.base.gui.widgets.BasePopupMenu;
// IV-V1-2-1 変更行
//import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTable;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseTable;
// IV-V1-2-1 削除開始
//import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTableCellInfo;
// CWK2-0057 FC 追加行
//import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTableDataView;
//import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTableRow;
//import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTableRowGroup;
// IV-V1-2-1 削除終了
// IV-V1-2-1 追加開始
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseTableRow;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseTableRowGroup;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseTableCellRange;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.BaseTableDataModel;
// IV-V1-2-1 追加終了
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTextArea;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTextField;
import jp.co.ntt_f.ops.client.base.gui.widgets.BaseTitledBorder;
// CWK2-0057 FC 追加開始
// IV-V1-2-1 変更開始
//import jp.co.ntt_f.ops.client.base.gui.widgets.IBaseTableRow;
//import jp.co.ntt_f.ops.client.base.gui.widgets.IBaseTableRowGroup;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.IBaseTableRow;
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.IBaseTableRowGroup;
// IV-V1-2-1 変更終了
// IV-V1-2-1 追加行
import jp.co.ntt_f.ops.client.base.gui.widgets.jtable.MyBevelBorder;
// CWK2-0057 FC 追加終了
import jp.co.ntt_f.ops.client.base.net.CommunicationClient;
import jp.co.ntt_f.ops.client.base.util.CacheObject;
import jp.co.ntt_f.ops.client.base.util.ClientUtil;
import jp.co.ntt_f.ops.client.common.constants.BaseColorConstants;
import jp.co.ntt_f.ops.client.common.constants.DialogConstants;
import jp.co.ntt_f.ops.client.common.constants.ScreenColorConstants;
// v4-3-2 追加開始
import jp.co.ntt_f.ops.client.common.gui.menu.IExternalSystemUrlCallBack;
// II-V1-5-7 追加行
import jp.co.ntt_f.ops.client.common.gui.menu.IMapSysCP;
import jp.co.ntt_f.ops.client.common.gui.menu.ITrblSupportCP;
// II-V1-5-7 追加行
import jp.co.ntt_f.ops.client.common.gui.menu.MapSysCP;
import jp.co.ntt_f.ops.client.common.gui.menu.TrblSupportCP;
// v4-3-2 追加終了
// CWK2-0048 PT2 追加開始
import jp.co.ntt_f.ops.client.common.transitioncontrol.AlreadyCreatedException;
import jp.co.ntt_f.ops.client.common.transitioncontrol.FrameFactory;
import jp.co.ntt_f.ops.client.common.transitioncontrol.TransitionException;
// CWK2-0048 PT2 追加終了
// CWK2-0074 SI4 修正行
// II-V1-5-7 削除行
//import jp.co.ntt_f.ops.client.common.util.misc.MapSysUtil;
import jp.co.ntt_f.ops.client.common.util.misc.SsoBrowserLauncher;
import jp.co.ntt_f.ops.client.monitoring.monitoring.accominfodetail.accominfodetail.AccomInfoDetailCL;
import jp.co.ntt_f.ops.client.monitoring.monitoring.accominfodetail.accominfodetail.AccomInfoDetailCP;
import jp.co.ntt_f.ops.client.monitoring.monitoring.bkupequipinfo.bkupequipinfo.BkupEquipInfoCL;
import jp.co.ntt_f.ops.client.monitoring.monitoring.bkupequipinfo.bkupequipinfo.BkupEquipInfoCP;
// CWK2-0057 FC 追加行
import jp.co.ntt_f.ops.client.monitoring.monitoring.common.constants.ChngShowBtnConstants;
import jp.co.ntt_f.ops.client.monitoring.monitoring.engmanageinfodisp.engmanageinfodisp.EngManageInfoDispCL;
import jp.co.ntt_f.ops.client.monitoring.monitoring.engmanageinfodisp.engmanageinfodisp.EngManageInfoDispCP;
import jp.co.ntt_f.ops.client.monitoring.monitoring.macroalarmconddisp.macroalarmconddisp.MacroAlarmCondDispCL;
import jp.co.ntt_f.ops.client.monitoring.monitoring.macroalarmconddisp.macroalarmconddisp.MacroAlarmCondDispCP;
import jp.co.ntt_f.ops.client.monitoring.monitoring.powerfailinfodisp.powerfailinfodisp.PowerfailInfoDispCL;
import jp.co.ntt_f.ops.client.monitoring.monitoring.powerfailinfodisp.powerfailinfodisp.PowerfailInfoDispCP;
import jp.co.ntt_f.ops.client.operation.equipinfoget.checkinfodisp.checkinfodisp.CheckInfoDispCL;
import jp.co.ntt_f.ops.client.operation.equipinfoget.checkinfodisp.checkinfodisp.CheckInfoDispCP;
import jp.co.ntt_f.ops.client.operation.equipinfoget.opestatinfodisp.opestatinfodisp.OpeStatInfoCP;
import jp.co.ntt_f.ops.client.operation.equipinfoget.opestatinfodisp.opestatinfodisp.OpeStatInfoDispCL;
//CWK2-0030PT3 追加開始
import jp.co.ntt_f.ops.client.operation.equipinfoget.opestatinfodisp.opestatinfosetup.OpeStatInfoSetupCL;
//CWK2-0030PT3 追加終了
import jp.co.ntt_f.ops.client.operation.equipinfoget.regintmeasdisp.regintmeasdisp.RegIntMeasDispCL;
import jp.co.ntt_f.ops.client.operation.equipinfoget.regintmeasdisp.regintmeasdisp.RegIntMeasDispCP;
import jp.co.ntt_f.ops.client.support.base.AbstractSupportFrame;
//CWK2-0141SP 追加
import jp.co.ntt_f.ops.client.support.common.IAllAreaMessageReceiver;
import jp.co.ntt_f.ops.client.support.common.IMessageReceiver;
import jp.co.ntt_f.ops.client.support.common.IParameterReceiver;
import jp.co.ntt_f.ops.client.support.common.SComEventThread;
import jp.co.ntt_f.ops.client.support.common.SComFomatter;
import jp.co.ntt_f.ops.client.support.common.SComScAuthorityJudge;
// IV-V1-2-1 削除行
//import jp.co.ntt_f.ops.client.support.common.SComTableRowGroupActionListener;
import jp.co.ntt_f.ops.client.support.common.StringSplitter;
// IV-V1-2-1 追加行
import jp.co.ntt_f.ops.client.support.common.TableCellPanel;
import jp.co.ntt_f.ops.client.support.contact.contactlist.contactlist.ContactListCL;
import jp.co.ntt_f.ops.client.support.contact.contactlist.contactlist.ContactListCP;
import jp.co.ntt_f.ops.client.support.eventhistory.eventhistorysrch.eventhistorysrch.EventHistorySrchCL;
import jp.co.ntt_f.ops.client.support.eventhistory.eventhistorysrch.eventhistorysrch.EventHistorySrchCP;
// v3_2-35 削除開始
//import jp.co.ntt_f.ops.client.support.support.alarm.alarmsetuplist.AlarmSetParamCP;
//import jp.co.ntt_f.ops.client.support.support.alarm.alarmsetuplist.AlarmSetupListCL;
// v3_2-35 削除終了
// IV-V1-2-1 削除開始
//import jp.co.ntt_f.ops.client.support.support.makeropen.makeropensetuplist.MakerOpenSetupListCL;
//import jp.co.ntt_f.ops.client.support.support.makeropen.makeropensetuplist.MakerOpenSetupListCP;
// IV-V1-2-1 削除終了
// IV-V1-2-1 追加行
import jp.co.ntt_f.ops.client.support.support.supportbasic.common.IInputSupportEndInfoCallBack;
import jp.co.ntt_f.ops.client.support.support.supportbasic.common.InputSupportEndInfoCL;
import jp.co.ntt_f.ops.client.support.support.supportbasic.common.SupportEndCP;
import jp.co.ntt_f.ops.client.support.support.supportbasic.common.SupportEntryCP;
import jp.co.ntt_f.ops.client.support.support.supportbasic.common.SupportInfoListFileOutput;
import jp.co.ntt_f.ops.client.support.support.supportbasic.common.SupportInfoPrintXmlHelper;
//CWK2-0141SP 追加
import jp.co.ntt_f.ops.client.support.support.supportbasic.common.SupportOpcChangeUtil;
import jp.co.ntt_f.ops.client.support.support.supportbasic.relatedfile.RelatedFileCL;
import jp.co.ntt_f.ops.client.support.support.supportbasic.relatedfile.RelatedFileCP;
import jp.co.ntt_f.ops.client.support.support.supportbasic.supporthistorychg.SupportHistoryChgCL;
import jp.co.ntt_f.ops.client.support.support.supportbasic.supporthistoryentry.SupportHistoryEntryCL;
// IV-V1-2-1 追加開始
import jp.co.ntt_f.ops.client.support.support.supportbasic.supportinfosearchcondsetup.SupportInfoSearchCondSetupCL;
import jp.co.ntt_f.ops.client.support.support.supportbasic.supportinfosearchcondsetup.SupportInfoSearchCondSetupCP;
// IV-V1-2-1 追加終了
import jp.co.ntt_f.ops.client.support.support.supportcontact.custcontactlistofbill.CustContactListOfBillCL;
import jp.co.ntt_f.ops.client.support.support.supportcontact.custcontactlistofbill.CustContactListOfBillCP;
import jp.co.ntt_f.ops.client.support.support.supportcontact.custcontactlistofequip.CustContactListOfEquipCL;
import jp.co.ntt_f.ops.client.support.support.supportcontact.custcontactlistofequip.CustContactListOfEquipCP;
import jp.co.ntt_f.ops.client.support.support.supportcontact.epccontactlist.EPCContactListCL;
import jp.co.ntt_f.ops.client.support.support.supportcontact.epccontactlist.EPCContactListInitCP;
import jp.co.ntt_f.ops.client.support.support.supportcontact.makercontactlist.MakerContactListCL;
import jp.co.ntt_f.ops.client.support.support.supportcontact.makercontactlist.MakerContactListInitCP;
import jp.co.ntt_f.ops.client.support.support.supportcontact.nttffecontactlist.NTTFFEContactListCL;
import jp.co.ntt_f.ops.client.support.support.supportcontact.nttffecontactlist.NTTFFEContactListCP;
// v4-3-3 削除開始
//import jp.co.ntt_f.ops.client.support.support.troublecard.troublecardlist.TroubleCardListCL;
//import jp.co.ntt_f.ops.client.support.support.troublecard.troublecardlist.TroubleCardListCP;
// v4-3-3 削除終了
import jp.co.ntt_f.ops.common.bizcomponent.sotitree.SComSotiTreeGetBO;
import jp.co.ntt_f.ops.common.constants.BkeiFlgConstants;
import jp.co.ntt_f.ops.common.constants.EKnsaConstants;
import jp.co.ntt_f.ops.common.constants.EngineFlgConstants;
import jp.co.ntt_f.ops.common.constants.EnsikenFlgConstants;
import jp.co.ntt_f.ops.common.constants.GekijinFlgConstants;
import jp.co.ntt_f.ops.common.constants.HeHuFlgConstants;
import jp.co.ntt_f.ops.common.constants.HoudenFlgConstants;
import jp.co.ntt_f.ops.common.constants.JohoKbnCdConstants;
import jp.co.ntt_f.ops.common.constants.JohoKbnNmConstants;
import jp.co.ntt_f.ops.common.constants.JohoSbtFlgConstants;
import jp.co.ntt_f.ops.common.constants.KaketukeCdConstants;
import jp.co.ntt_f.ops.common.constants.KaketukeReCdConstants;
import jp.co.ntt_f.ops.common.constants.KeihoDtSbtFlgConstants;
import jp.co.ntt_f.ops.common.constants.KeihoMskFlgConstants;
import jp.co.ntt_f.ops.common.constants.KeihoMskcFlgConstants;
import jp.co.ntt_f.ops.common.constants.KeihoSibtCdConstants;
import jp.co.ntt_f.ops.common.constants.KeihouSbtCdConstants;
//CWK2-0103MA 削除開始
//import jp.co.ntt_f.ops.common.constants.KeizokuFlgConstants;
//CWK2-0103MA 削除終了
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
//CWK2-0141SP 追加
import jp.co.ntt_f.ops.common.constants.OpcHyoujiFlgConstants;
import jp.co.ntt_f.ops.common.constants.OpsSbtCdConstants;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
import jp.co.ntt_f.ops.common.constants.ReSikenFlgConstants;
import jp.co.ntt_f.ops.common.constants.RenDenCdConstants;
import jp.co.ntt_f.ops.common.constants.RenEndCdConstants;
import jp.co.ntt_f.ops.common.constants.RenrakuDomConstants;
import jp.co.ntt_f.ops.common.constants.RenrakuKekaConstants;
import jp.co.ntt_f.ops.common.constants.SikenFlgConstants;
import jp.co.ntt_f.ops.common.constants.SinsetuFlgConstants;
import jp.co.ntt_f.ops.common.constants.SotiIfCdConstants;
import jp.co.ntt_f.ops.common.constants.SupportInfoReqSbtCdConstants;
import jp.co.ntt_f.ops.common.constants.SyuuriCdConstants;
import jp.co.ntt_f.ops.common.constants.TaiouJyoutaiCdConstants;
import jp.co.ntt_f.ops.common.constants.TaiouSotiSbtCdConstants;
import jp.co.ntt_f.ops.common.constants.TidenMskFlgConstants;
import jp.co.ntt_f.ops.common.constants.TidenMskcFlgConstants;
import jp.co.ntt_f.ops.common.constants.TokuteiOnFlgConstants;
import jp.co.ntt_f.ops.common.constants.TushinCFlgConstants;
import jp.co.ntt_f.ops.common.constants.UserDivCdConstants;
import jp.co.ntt_f.ops.common.constants.ZerohouCdConstants;
// III-V1-5-11 追加行
import jp.co.ntt_f.ops.message.cs.common.SsoBrowserGetOpcSbtCdReplyMsgBO;
import jp.co.ntt_f.ops.message.cs.support.common.AbstractSupportRequestMsgBO;
import jp.co.ntt_f.ops.message.cs.support.common.SComSupportBasicEntryBO;
//CWK2-0141SP 追加開始
import jp.co.ntt_f.ops.message.cs.support.common.SupportOpcChangeListBO;
import jp.co.ntt_f.ops.message.cs.support.common.SupportOpcChangeBO;
//CWK2-0141SP 追加終了
import jp.co.ntt_f.ops.message.cs.support.supportbasic.common.SupportBasicOutputBO;
import jp.co.ntt_f.ops.message.cs.support.supportbasic.common.SupportFdcCardBO;
import jp.co.ntt_f.ops.message.cs.support.supportbasic.common.SupportHistoryOutputBO;
import jp.co.ntt_f.ops.message.cs.support.supportbasic.common.SupportInfoReqBO;
import jp.co.ntt_f.ops.message.cs.support.supportbasic.common.SupportInfoResBO;
import jp.co.ntt_f.ops.message.cs.support.supportbasic.common.SupportInfoSearchBO;
import jp.co.ntt_f.ops.message.cs.support.supportbasic.common.SupportMakerOpenBO;
import jp.co.ntt_f.ops.message.cs.support.supportbasic.common.SupportRunStatusBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttf.sso.common.SSOConst;
// IV-V1-2-1 削除開始
//import com.klg.jclass.table.JCCellRange;
//import com.klg.jclass.table.JCTableEnum;
// IV-V1-2-1 削除終了

/**
 * <p>[概 要] 対応情報詳細画面クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JDK 21.0.8, Raspberry 1.4.1, WebLogic 14.1.2</p>
 * <p>[履 歴] 2005/11/15 CWK2-0050PT 対応。
 *            2006/03/14 CWK2-0192PT,CWK2-0193PT 対応。
 *            2006/03/30 CWK2-0074 SI4 対応。
 *            2006/04/11 CWK2-0102SI4 対応。
 *            2006/04/17 CWK2-0067 SP  対応。
 *            2006/04/19 CWK2-0103SI4 対応。
 *            2006/4/20  CWK2-0053 SI4 対応。
 *            2006/04/25 CWK2-0141SP 対応。
 *            2006/05/02 CWK2-0057FC 対応。
 *            2006/05/08 CWK2-0149SP 対応。
 *            2006/05/08 CWK2-0206 SI4 対応。
 *            2006/05/08 CWK2-0207 SI4 対応。
 *            2006/05/08 CWK2-0208 SI4 対応。
 *            2006/05/08 CWK2-0209 SI4 対応。
 *            2006/05/08 CWK2-0210 SI4 対応。
 *            2006/05/08 CWK2-0135 SI4 対応。
 *            2006/05/08 CWK2-0015 FC 対応。
 *            2006/05/25 CWK2-0010 PT2 対応
 *            2006/05/25 CWK2-0075 PT2 対応。
 *            2006/06/01 CWK2-0148 FC 対応。
 *            2006/06/21 CWK2-0108PT2 対応。
 *            2006/06/27 CWK2-0048 PT2対応。
 *            2006/06/27 CWK2-0047 PT2対応。
 *            2006/06/27 CWK2-0066 FC 対応。
 *            2006/06/27 CWK2-0049PT2 対応。
 *            2006/06/27 CWK2-0050 PT2対応。
 *            2006/06/28 CWK2-0019 FC 対応。
 *            2006/06/28 CWK2-0051PT2 対応。
 *            2006/06/29 CWK2-0019PT2 対応。
 *            2006/07/19 CWK2-0030PT3 対応。
 *            2006/07/28 CWK2-0027MA 対応。
 *            2006/08/16 CWK2-0103MA 対応。
 *            2007/01/15 v2_2-32 変更。
 *            2007/02/13 v2_2-05,15,18,32,50 変更
 *            2007/02/14 CW22-7019SI 対応
 *            2007/03/12 CW22-0176SI 対応
 *            2007/03/20 CW22-0202SI 対応。
 *            2008/01/23 v3_2-35 削除。
 *            2008/05/08 CW32-0503SI 対応。
 *            2009/08/19 v4-3-2 追加。
 *            2009/09/01 v4-3-3 削除。
 *            2012/06/18 II-V1-5-7 変更。
 *            2017/04/19 III-V1-5-9 変更。
 *            2017/05/26 III-V1-5-10 変更。
 *            2017/12/06 III-V1-5-11 変更。
 *            2026/03/06 IV-V1-2-1,IV-V1-2-3 対応。</p>
 * <p>Copyright(c) 2005,2027 NTT Anode Energy Corporation. All rights reserved.</p>
 * <p>$Revision: 1.4 $</p>
 * @author 宋 万発 初版
 * @author 2006/03/14 武正 貴嗣 CWK2-0192PT,CWK2-0193PT 対応
 * @author 2006/03/30 千葉 哲也 CWK2-0074 SI4 対応
 * @author 2006/04/11 内海 淳 CWK2-0102SI4 対応
 * @author 2006/04/17 中村 哲也 CWK2-0067 SP  対応
 * @author 2006/04/19 中村 哲也 CWK2-0103SI4  対応
 * @author 2006/4/20 山中 泉 CWK2-0053 SI4 バグ修正
 * @author 2006/04/25 内海 淳 CWK2-0141SP 対応
 * @author 2006/05/02 山中 泉 CWK2-0057FC 対応
 * @author 2006/05/08 山中 泉 CWK2-0149SP 対応
 * @author 2006/05/08 辻本 雅章 CWK2-0206 SI4 対応
 * @author 2006/05/08 辻本 雅章 CWK2-0207 SI4 対応
 * @author 2006/05/08 辻本 雅章 CWK2-0208 SI4 対応
 * @author 2006/05/08 辻本 雅章 CWK2-0209 SI4 対応
 * @author 2006/05/08 辻本 雅章 CWK2-0210 SI4 対応
 * @author 2006/05/08 辻本 雅章 CWK2-0135 SI4 対応
 * @author 2006/05/08 相原 淳二 CWK2-0015 FC 対応
 * @author 2006/05/25 和泉 龍 CWK2-0010 PT2 対応
 * @author 2006/05/25 相原 淳二 CWK2-0075 PT2 対応
 * @author 2006/06/01 山中 泉 CWK2-0148 FC 対応
 * @author 2006/06/21 西村 正英 CWK2-0108PT2 対応
 * @author 2006/06/27 和泉 龍 CWK2-0048 PT2対応
 * @author 2006/06/27 和泉 龍 CWK2-0047 PT2対応
 * @author 2006/06/27 和泉 龍 CWK2-0066 FC 対応
 * @author 2006/06/27 和泉 龍 CWK2-0049PT2 対応
 * @author 2006/06/27 和泉 龍 CWK2-0050 PT2対応
 * @author 2006/06/28 相原 淳二 CWK2-0019 FC 対応
 * @author 2006/06/28 和泉 龍 CWK2-0051PT2 対応
 * @author 2006/06/29 内海 淳 CWK2-0019PT2 対応
 * @author 2006/07/19 内海 淳 CWK2-0030PT3 対応
 * @author 2006/07/28 内海 淳 CWK2-0027MA 対応
 * @author 2006/08/16 内海 淳 CWK2-0103MA 対応
 * @author 2007/01/15 田中 正晃 v2_2-32 変更
 * @author 2007/02/13 小西仁志 v2_2-05,15,18,32,50変更
 * @author 2007/02/13 小西仁志 CW22-7019SI 対応
 * @author 2007/03/12 小西仁志 CW22-0176SI 対応
 * @author 2007/03/20 寺下 真理子 CW22-0202SI 対応
 * @author 2008/01/23 阿部 雄太 v3_2-35 削除
 * @author 2008/05/08 阿部 雄太 CW32-0503SI 対応
 * @author 2009/08/19 阿部 雄太 v4-3-2 追加
 * @author 2009/09/01 阿部 雄太 v4-3-3 削除
 * @author 2012/06/18 林 範そく II-V1-5-7 変更
 * @author 2017/04/19 鈴木 蒼也 III-V1-5-9 変更
 * @author 2017/05/26 鈴木 蒼也 III-V1-5-10 変更
 * @author 2017/12/06 陳 ろ III-V1-5-11 変更
 * @author 2026/03/06 久保田 萌実 IV-V1-2-1,IV-V1-2-3 対応
 */
//CWK2-0141SP 修正開始
//public class SupportInfoCL
//        extends AbstractSupportFrame
//        implements IParameterReceiver, IMessageReceiver, IInputSupportEndInfoCallBack {
public class SupportInfoCL
        extends AbstractSupportFrame
        implements IParameterReceiver, IMessageReceiver, IInputSupportEndInfoCallBack, IAllAreaMessageReceiver
                  // v4-3-2追加行
                  , IExternalSystemUrlCallBack
                  {
//CWK2-0141SP 修正終了

    /**
     * 機能IDに画面IDを設定します。
     */
    private static final String FUNCTION_ID = "F010500";

    /**
     * 機能名に画面名を設定します。
     */
    private static final String FUNCTION_NAME = "対応情報詳細";

    /**
     * メッセージIDです。
     */
    private static final String MESSAGE_ID = "BF0400";

    /**
     * メーカ公開確認ダイアログのメッセージＩＤです。
     */
    private static final String ALARM_EXIST_WARNING = "CF15001";

    /**
     * 履歴削除確認ダイアログのメッセージＩＤです。
     */
    private static final String HISTORY_DEL_CONFIRM = "CZ00016";

    /**
     * 処理例外の場合のメッセージＩＤです。
     */
    private static final String MESSAGE_ID_EXCEPTION = "CZ00102";

    /**
     * 検索結果がゼロ件だった場合のメッセージIDです。
     */
    private static final String SEARCH_RESULT_ZERO = "CZ00013";

    /**
     * データが削除されました場合のメッセージIDです。
     */
    private static final String SEARCH_RESULT_DELETED = "CZ00121";

    //v2_2-23追加開始
    /**
     * 警報ＩＤ検索結果がゼロ件だった場合のメッセージIDです。
     */
    private static final String KEIHO_RESULT_ZERO = "CZ00102";
    //v2_2-23追加終了
    /**
     * ファイル出力失敗の場合のメッセージＩＤです。
     */
    private static final String MESSAGE_ID_OUTPUT_EXCEPTION = "CZ00112";

    /**
     * ブラウザ表示失敗の場合のメッセージＩＤです。
     */
    private static final String MESSAGE_ID_SHOWIE_EXCEPTION = "CZ00115";

    /**
     * ＵＲＬ起動処理で失敗した場合のメッセージＩＤです。
     */
    private static final String MESSAGE_ID_URL_ERROR = "CZ00113";

    /**
     * システム異常エラーのログメッセージＩＤです。
     */
    private static final String SYSTEM_ERROR_MESSAGE = "LZ00104";

    //v2_2-50追加開始
    /**
     * 該当データ無しの場合に出力するダイアログのメッセージ ID です。
     */
    private static final String DATA_ERROR_DIALOG = "CF15010";
    //v2_2-50追加終了

    //CWK2-0010PT2 削除開始
//    /**
//     * 地図情報エラー時(ERROR)のメッセージＩＤです。
//     */
//    private static final String MAP_ERROR_MESSAGE_C = "CZ00109";
//
//    /**
//     * 地図情報エラー時(INFORMATION)のメッセージＩＤです。
//     */
//    private static final String MAP_INFORMATION_MESSAGE_C = "CZ00110";
//
//    /**
//     * 地図情報エラー時(WARNING)のメッセージＩＤです。
//     */
//    private static final String MAP_WARNING_MESSAGE_C = "CZ00111";
//
//    /**
//     * 地図情報エラー時(ERROR)のログメッセージＩＤです。
//     */
//    private static final String MAP_ERROR_MESSAGE_L = "LZ00115";
//
//    /**
//     * 地図情報エラー時(INFORMATION)のログメッセージＩＤです。
//     */
//    private static final String MAP_INFORMATION_MESSAGE_L = "LZ00116";
//
//    /**
//     * 地図情報エラー時(WARNING)のログメッセージＩＤです。
//     */
//    private static final String MAP_WARNING_MESSAGE_L = "LZ00117";
//
    //CWK2-0010PT2 削除終了

    // v4-3-2追加開始
    /**
     * ＵＲＬ起動処理で失敗した場合の警告ログのメッセージＩＤです。
     */
    private static final String MESSAGE_ID_URL_WARN_LOG = "LZ00124";
    // v4-3-2追加終了

    // CWK2-0067SP 追加開始
    /**
     * 選択数上限値エラーのメッセージＩＤです。
     */
    private static final String SELECT_UPPER_LIMIT_ERROR = "CF00001";

    //v2_2-50追加開始
    /**
     * ＳＣ再引継ぎ確認ダイアログのメッセージＩＤです。
     */
    private static final String MESSAGE_ID_SCSAIHIKITSUGI = "CF15015";
    //v2_2-50追加終了

    // III-V1-5-11 追加開始
    /**
     * 通信異常の場合のメッセージＩＤです。
     */
    private static final String MESSAGE_ID_CONNECT_EXCEPTION = "CZ00103";

    /**
     * 東西OPC識別CDの取得が異常の場合に出力する異常ログのメッセージＩＤです。
     */
    private static final String GET_OPC_ERROR = "CZ00132";

    /**
     * 接続時タイムアウト、通信異常の時にメッセージに付与するパラメータです。
     */
    private static final String[] MESSAGE_PARAM = {"端末", "業務サーバ"};
    // III-V1-5-11 追加終了

    /**
     * 選択できる上限値のデフォルト値です。
     */
    private static final int DEFAULT_SELECT_UPPER_LIMIT = 500;
    // CWK2-0067SP 追加終了

    /**
     * 対応完了者情報BOを格納する為のキーです。
     */
    private static final String TAIOU_END_BO = ClientUtil.SUPPORT_END_BO;

    /**
     * 進捗状態初期表示です。
     */
    private static final String CHAR_OF_INIT_STATUS = "\n  －";

    /**
     * 接続の取得に失敗した場合に出力するダイアログのメッセージ ID です。
     */
    private static final String CONNECTION_ERROR_DIALOG = "CZ00103";

    //CWK2-0010PT2 削除開始
//    /**
//     * 接続時タイムアウトの場合に出力するダイアログのメッセージ ID です。
//     */
//    private static final String TIMEOUT_ERROR_DIALOG = "CZ00104";
//
    //CWK2-0010PT2 削除終了
    /**
     * 接続の取得に失敗した場合に出力する異常ログのメッセージ ID です。
     */
    private static final String CONNECTION_ERROR_LOG = "LZ00102";

    //CWK2-0010PT2 削除開始
//    /**
//     * 接続時タイムアウトの場合に出力する異常ログのメッセージ ID です。
//     */
//    private static final String TIMEOUT_ERROR_LOG = "LZ00103";
//
    //CWK2-0010PT2 削除終了

    //CWK2-0027MA 追加開始
    /**
     * 定数「－」です。
     */
    private static final String STR_NULL = "－";
    //CWK2-0027MA 追加終了

    //CWK2-0027MA 追加開始
    /**
     * 定数「？」です。
     */
    private static final String STR_NO_DATA = "？";
    //CWK2-0027MA 追加終了

    /**
     * テーブルカラムヘッダ名称です。
     */
    //CWK2-0103MA 修正開始
    //public static final String[][] TABLE_COLUMN_HEDAER = {
    public static final String[][] TABLE_COLUMN_HEDAER = {
    //CWK2-0103MA 修正終了
            // IV-V1-2-1 変更開始
//            {"選択", "対応日時", "対応区分", "エリア", "フロア" + ClientUtil.LINE_SEPARATOR + "設備"
//                + ClientUtil.LINE_SEPARATOR + "号器", "",
//                "警報種別", "", "", "", "", "", "", "対応先", "", "対応者", "対応内容", "", "", "", "", "", "", "",
//                "通信" + ClientUtil.LINE_SEPARATOR + "異常" + ClientUtil.LINE_SEPARATOR + "マスク", ""},
//            {"", "", "", "県域", "", "資産管理会社", "警報内容", "計測", "診断",
//                    "ＲＥ", "設備", "遠隔", "設備", "", "連絡", "", "", "",
//                    "連絡手段", "メール受領", "関連", "警報", "停電", "放電中", "", "Ｂ系"},
//            {"", "", "", "サービスセンタ", "", "資産管理事業所", "発生／復旧", "情報", "情報", "試験",
//                    "試験", "試験", "新設", "", "方向", "", "", "", "連絡結果", "確認日時",
//                    "ファイル", "マスク", "マスク", "マスク", "", "マスク"},
            {"", "", "", "エリア", "フロア", "",
                "警報種別", "", "", "", "", "", "", "", "", "", "", "", "", "", "", "", "", "",
                "通信", ""},
            {"選択", "対応日時", "対応区分", "県域", "設備", "資産管理会社", "警報内容", "計測", "診断",
                  "ＲＥ", "設備", "遠隔", "設備", "対応先", "連絡", "対応者", "対応内容", "",
                  "連絡手段", "メール受領", "関連", "警報", "停電", "放電中", "異常", "Ｂ系"},           
            {"", "", "", "サービスセンタ", "号器", "資産管理事業所", "発生／復旧", "情報", "情報", "試験",
                    "試験", "試験", "新設", "", "方向", "", "", "", "連絡結果", "確認日時",
                    "ファイル", "マスク", "マスク", "マスク", "マスク", "マスク"},
            // IV-V1-2-1 変更終了
            {"", "", "", "ビル", "", "", "対応分類", "", "", "", "", "", "", "",
                    "", "", "", "", "", "", "", "", "", "", "", ""}};

    /**
     * テーブルカラムヘッダの数です。
     */
    private static final int TABLE_COLUMN_SIZE = TABLE_COLUMN_HEDAER[0].length;

    /**
     * データ追加時の改行数です。
     */
    private static final int INCREMENT_GAP = 4;

    /**
     * テーブル詳細行HEIGHTです。
     */
    private static final int ROW_HEIGHT = 21;

    /**
     *  メニューアイテムの数です。
     */
    //CWK2-0141SP 修正
    //private static final int COUNT_ITEMS = 37;
    //v2_2-50変更行
    //private static final int COUNT_ITEMS = 39;
    // v4-3-2変更開始
    //private static final int COUNT_ITEMS = 40;
    private static final int COUNT_ITEMS = 41;
    // v4-3-2変更終了

    /**
     * 対応完了メニューアイテムを表す区分です。
     */
    private static final int TAIOU_OVER_ITEM = 0;

    /**
     * 再対応メニューアイテムを表す区分です。
     */
    private static final int TAIOU_AGAIN_ITEM = 1;

    /**
     * アラームメニューアイテムを表す区分です。
     */
    private static final int ARAM_ITEM = 2;

    // v4-3-3 削除開始
    /**
     * ＦＤＣメニューアイテムを表す区分です。
     */
    //private static final int FDC_ITEM = 3;
    // v4-3-3 削除終了

    /**
     * メーカ公開メニューアイテムを表す区分です。
     */
    private static final int MAKER_OPEN_ITEM = 4;

    /**
     * 履歴追加（手入力）メニューアイテムを表す区分です。
     */
    private static final int HISTORY_HANDINTO_ITEM = 5;

    /**
     * 履歴追加（イベント）メニューアイテムを表す区分です。
     */
    private static final int HISTORY_EVENT_ITEM = 6;

    /**
     * 履歴変更メニューアイテムを表す区分です。
     */
    private static final int HISTORY_CHG_ITEM = 7;

    /**
     * 履歴削除メニューアイテムを表す区分です。
     */
    private static final int HISTORY_DEL_ITEM = 8;

    /**
     * 関連ファイルメニューアイテムを表す区分です。
     */
    private static final int RELATED_FILE_ITEM = 9;

    /**
     * 定間隔計測（設備）メニューアイテムを表す区分です。
     */
    private static final int TTKSK_EQUIP_ITEM = 10;

    /**
     * 定間隔計測（ビル）メニューアイテムを表す区分です。
     */
    private static final int TKSK_BILL_ITEM = 11;

    /**
     * 定間隔計測（蓄電池）メニューアイテムを表す区分です。
     */
    private static final int TKSK_CKDC_ITEM = 12;

    /**
     * 定間隔計測（ＥＮＧ）メニューアイテムを表す区分です。
     */
    private static final int TKSK_ENG_ITEM = 13;

    /**
     * イベントメニューアイテムを表す区分です。
     */
    private static final int EVENT_HISTORY_ITEM = 14;

    /**
     * 運転状態メニューアイテムを表す区分です。
     */
    private static final int RUN_JYOUTAI_ITEM = 15;

    /**
     * 地図情報メニューアイテムを表す区分です。
     */
    private static final int MAP_INFO_ITEM = 16;

    /**
     * ビル情報メニューアイテムを表す区分です。
     */
    private static final int BIL_INFO_ITEM = 17;

    /**
     * 設備情報メニューアイテムを表す区分です。
     */
    private static final int EQUIPMENT_INFO_ITEM = 18;
    // IV-V1-2-1 削除開始
    ///**
    // * 作業計画情報メニューアイテムを表す区分です。
    // */
    //private static final int SAGYOUPLAN_INFO_ITEM = 19;
    // IV-V1-2-1 削除終了
    /**
     * 周知連絡メニューアイテムを表す区分です。
     */
    private static final int SYUUCHI_RENNRAKU_ITEM = 20;

    /**
     * 図面管理メニューアイテムを表す区分です。
     */
    private static final int PCAD_ITEM = 21;

    /**
     * 災対機器情報メニューアイテムを表す区分です。
     */
    private static final int SD_MACHINE_INFO_ITEM = 22;

    /**
     * 警報マスク一覧メニューアイテムを表す区分です。
     */
    private static final int WARNNING_MASKLIST_ITEM = 23;

    /**
     * 通信異常詳細メニューアイテムを表す区分です。
     */
    private static final int NEWSERROR_SYOUSAI_ITEM = 24;

    /**
     * 受電形態情報メニューアイテムを表す区分です。
     */
    private static final int TEIDENN_INFO_ITEM = 25;

    /**
     * ＥＮＧ情報メニューアイテムを表す区分です。
     */
    private static final int ENG_INFO_ITEM = 26;

    /**
     * Ｂ系装置情報メニューアイテムを表す区分です。
     */
    private static final int B_MACHINE_INFO_ITEM = 27;

    /**
     * マクロ警報情報メニューアイテムを表す区分です。
     */
    private static final int MACRO_WARNNING_INFO_ITEM = 28;

    /**
     * 計測情報メニューアイテムを表す区分です。
     */
    private static final int KEISOKU_INFO_ITEM = 29;

    /**
     * 診断情報メニューアイテムを表す区分です。
     */
    private static final int MEASURED_INFO_ITEM = 30;

    /**
     * お客様連絡先一覧（設備）メニューアイテムを表す区分です。
     */
    private static final int CUSTCONTACTLIST_OFEQUIP_ITEM = 31;

    /**
     * お客様連絡先一覧（ビル）メニューアイテムを表す区分です。
     */
    private static final int CUSTCONTACTLIST_OFBILL_ITEM = 32;

    /**
     * NTTFFE連絡先一覧メニューアイテムを表す区分です。
     */
    private static final int NTTFFE_CONTACTLIST_ITEM = 33;

    /**
     * 電力会社連絡先一覧メニューアイテムを表す区分です。
     */
    private static final int EPC_CONTACTLIST_ITEM = 34;

    /**
     * メーカ連絡先一覧メニューアイテムを表す区分です。
     */
    private static final int MAKER_CONTACTLIST_ITEM = 35;

    /**
     *  連絡・配信メニューアイテムを表す区分です。
     */
    private static final int RENNRAKU_POST_ITEM = 36;

    //CWK2-0141SP 追加開始
    /**
     *  ＯＰＣ表示メニューアイテムを表す区分です。
     */
    private static final int SUPPORT_OPC_CHANGE_ON = 37;
    //CWK2-0141SP 追加終了

    //CWK2-0141SP 追加開始
    /**
     *  ＯＰＣ非表示メニューアイテムを表す区分です。
     */
    private static final int SUPPORT_OPC_CHANGE_OFF = 38;
    //CWK2-0141SP 追加終了

    //v2_2-50追加開始
    /**
     *  SC再引継ぎメニューアイテムを表す区分です。
     */
    private static final int SC_HIKITSUGI_ITEM = 39;
    //v2_2-50追加終了

    // v4-3-2追加開始
    /**
     *  代替ユニット検索メニューアイテムを表す区分です。
     */
    private static final int TRBL_SUPPORT_ITEM = 40;
    // v4-3-2追加終了

    /**
     *  自動再表示待機中です。
     */
    private static final String REFLESH_IN_WATING = "再表示待機中   ／";

    /**
     *  自動再表示処理中です。
     */
    private static final String REFLESH_IN_DOING = "再表示処理中...／";

    /**
     * デフォルト前景色です。
     */
    private Color defaultForeColor = BaseColorConstants.FORE_WIDGETS;

    /**
     * デフォルト背景色です。
     */
    private Color defaultBackColor = Color.LIGHT_GRAY;

    /**
     * デフォルト背景色です。
     */
    private Color renrakuBackColor = BaseColorConstants.BACK_TABLE_CELL;

    /**
     * 進捗状態対応中の背景色です。
     */
    private Color backSupportDoing = Color.ORANGE;

    /**
     * 進捗状態対応中の背景色です。
     */
    private Color backSupportDone = Color.MAGENTA;

    //CWK2-0103MA 削除開始
    ///**
    // * 警報継続中文字色（赤色）です。
    // */
    //private Color foreAlarmIn = Color.RED;
    //CWK2-0103MA 削除終了

    /**
     * 汎用エラー文字色（赤色）です。
     */
    private Color foreErrColor = Color.RED;

    /**
     * 画面起動制御です。
     */
    private static Map taiouIdMap = new HashMap();

    /**
     * 選択部品リストです。
     */
    List checkBoxList = new ArrayList();

    /**
     * 隠しボタンマップです。
     */
    Map hiddenButtonMap = new HashMap();

    /**
     * 対応履歴リストです。
     */
    List taiouRidList = new ArrayList();

    /**
     * メインパネルです。
     */
    private BasePanel mainPanel = null;

    /**
     * 対応基本情報パネルです。
     */
    private BasePanel panel1 = null;

    /**
     * 対応進捗状況パネルです。
     */
    private BasePanel panel2 = null;

    /**
     * 対応履歴情報パネルです。
     */
    private BasePanel panel3 = null;

    /**
     * 対応ボタンです。
     */
    private BaseButton button1 = null;

    /**
     * 情報ボタンです。
     */
    private BaseButton button2 = null;
    // IV-V1-2-1 削除開始
    ///**
    // * 連絡ボタンです。
    // */
    //private BaseButton button3 = null;
    // IV-V1-2-1 削除終了
    /**
     * 印刷ボタンです。
     */
    private BaseButton button4 = null;

    /**
     * ファイル出力ボタンです。
     */
    private BaseButton button5 = null;

    /**
     * 再表示ボタンです。
     */
    private BaseButton button6 = null;

    /**
     * 閉じるボタンです。
     */
    private BaseButton button7 = null;
    
    // IV-V1-2-3 追加開始
    /**
     * 対応検索ボタンです。
     */
    private BaseButton button8 = null;
    // IV-V1-2-3 追加終了

    /**
     * 対応番号ラベルです。
     */
    private BaseLabel label1 = null;

    /**
     * 対応番号テキストフィールドです。
     */
    private BaseTextField text1 = null;

    /**
     * 情報種別ラベルです。
     */
    private BaseLabel label2 = null;

    /**
     * 情報種別テキストフィールドです。
     */
    private BaseTextField text2 = null;

    /**
     * 情報区分ラベルです。
     */
    private BaseLabel label3 = null;

    /**
     * 情報区分テキストフィールドです。
     */
    private BaseTextField text3 = null;

    /**
     * 監視対象テキストフィールドです。
     */
    private BaseTextField text3a = null;

    /**
     * ＦＤＣラベルです。
     */
    private BaseLabel label4 = null;

    /**
     * ＦＤＣテキストフィールドです。
     */
    private BaseTextField text4 = null;

    /**
     * メーカ公開ラベルです。
     */
    private BaseLabel label5 = null;

    /**
     * メーカ公開テキストフィールドです。
     */
    private BaseTextField text5 = null;

    /**
     * ＥＮＧ設置ラベルです。
     */
    private BaseLabel label6 = null;

    /**
     * ＥＮＧ設置テキストフィールドです。
     */
    private BaseTextField text6 = null;

    /**
     * エリアラベルです。
     */
    private BaseLabel label7 = null;

    /**
     * エリアテキストフィールドです。
     */
    private BaseTextField text7 = null;

    /**
     * 県域ラベルです。
     */
    private BaseLabel label8 = null;

    /**
     * 県域テキストフィールドです。
     */
    private BaseTextField text8 = null;

    /**
     * サービスセンタラベルです。
     */
    private BaseLabel label9 = null;

    /**
     * サービスセンタテキストフィールドです。
     */
    private BaseTextField text9 = null;

    /**
     * ビルラベルです。
     */
    private BaseLabel label10 = null;

    /**
     * 特定作業フィールドです。
     */
    private BaseTextField text10a = null;

    /**
     * ビルテキストフィールドです。
     */
    private BaseTextField text10 = null;

    /**
     * フロアラベルです。
     */
    private BaseLabel label11 = null;

    /**
     * フロアテキストフィールドです。
     */
    private BaseTextField text11 = null;

    /**
     * 設備・号器ラベルです。
     */
    private BaseLabel label12 = null;

    /**
     * 設備・号器テキストフィールドです。
     */
    private BaseTextField text12 = null;

    /**
     * 発生日時ラベルです。
     */
    private BaseLabel label13 = null;

    /**
     * 発生日時テキストフィールドです。
     */
    private BaseTextField text13 = null;

    /**
     * 復旧日時ラベルです。
     */
    private BaseLabel label14 = null;

    /**
     * 復旧日時テキストフィールドです。
     */
    private BaseTextField text14 = null;

    /**
     * 警報種別ラベルです。
     */
    private BaseLabel label15 = null;

    /**
     * 警報種別テキストフィールドです。
     */
    private BaseTextField text15 = null;

    /**
     * 警報内容ラベルです。
     */
    private BaseLabel label16 = null;

    /**
     * 警報内容テキストフィールドです。
     */
    private BaseTextField text16 = null;

    /**
     * 対応分類ラベルです。
     */
    private BaseLabel label17 = null;

    /**
     * 対応分類テキストフィールドです。
     */
    private BaseTextField text17 = null;

    /**
     * ０報連絡ラベルです。
     */
    private BaseLabel label18 = null;

    /**
     * ０報連絡テキストフィールドです。
     */
    private BaseTextArea text18 = null;

    /**
     * 電力会社ラベルです。
     */
    private BaseLabel label19 = null;

    /**
     * 連絡ラベルです。
     */
    private BaseLabel label19a = null;

    /**
     * 電力会社連絡テキストフィールドです。
     */
    private BaseTextArea text19 = null;

    /**
     * 駆付け要請ラベルです。
     */
    private BaseLabel label20 = null;

    /**
     * 要請ラベルです。
     */
    private BaseLabel label20a = null;

    /**
     * 駆付け要請テキストフィールドです。
     */
    private BaseTextArea text20 = null;

    /**
     * 駆付ラベルです。
     */
    private BaseLabel label21 = null;

    /**
     * 駆付テキストフィールドです。
     */
    private BaseTextArea text21 = null;

    /**
     * 修理措置ラベルです。
     */
    private BaseLabel label22 = null;

    /**
     * 修理措置テキストフィールドです。
     */
    private BaseTextArea text22 = null;

    /**
     * 終報連絡ラベルです。
     */
    private BaseLabel label23 = null;

    /**
     * 終報連絡テキストフィールドです。
     */
    private BaseTextArea text23 = null;

    /**
     * 最終検査ラベルです。
     */
    private BaseLabel label24 = null;

    /**
     * 最終検査テキストフィールドです。
     */
    private BaseTextArea text24 = null;

    /**
     * 対応履歴情報テーブルです。
     */
    // IV-V1-2-1 削除開始
    //private BaseTable table1 = null;
    // IV-V1-2-1 追加開始
    
    /**
     * 対応履歴情報テーブル（固定データ）です。
     */
    private BaseTable fixedTable = null;
    
    /**
     * 対応履歴情報テーブル（横スクロールデータ）です。
     */
    private BaseTable scrollTable = null;
    
    /**
     * 対応履歴情報テーブル（固定ヘッダ）です。
     */
    private BaseTable fixedheaderTable = null;
    
    /**
     * 対応履歴情報テーブル（横スクロールヘッダ）です。
     */
    private BaseTable scrollheaderTable = null;

    /**
     * 処理状態ラベルです。
     */
    private BaseLabel label25 = null;

    /**
     * エラーメッセージラベルです。
     */
    private BaseLabel label26 = null;

    //v2_2-50追加開始
    /**
     * SC引継ラベルです。
     */
    private BaseLabel label27 = null;

    /**
     * SC引継テキストフィールドです。
     */
    private BaseTextField text27 = null;
    //v2_2-50追加終了

    //v2_2-32追加開始
    /**
     * OPC表示ラベルです。
     */
    private BaseLabel label28 = null;

    /**
     * OPC表示テキストフィールドです。
     */
    private BaseTextField text28 = null;
    //v2_2-32追加終了

    /** *********************対応ボタンメニュー********************* */

    /**
     * 対応ポップアップメニューです。
     */
    private BasePopupMenu supportPopupMenu = null;

    /**
     * 対応完了メニューアイテムです。
     */
    private BaseMenuItem taiouOverMenuItem = null;

    /**
     * 再対応メニューアイテムです。
     */
    private BaseMenuItem taiouAgianMenuItem = null;

    //CWK2-0141SP 追加開始
    /**
     * ＯＰＣ表示メニューアイテムです。
     */
    private BaseMenuItem supportOpcChangeOnMenuItem = null;
    //CWK2-0141SP 追加終了

    //CWK2-0141SP 追加開始
    /**
     * ＯＰＣ非表示メニューアイテムです。
     */
    private BaseMenuItem supportOpcChangeOffMenuItem = null;
    //CWK2-0141SP 追加終了

    //CW32-0503SI 削除開始
    /**
     * アラームメニューアイテムです。
     */
    //private BaseMenuItem aramMenuItem = null;
    //CW32-0503SI 削除終了

    //v4-3-3 削除開始
    /**
     * FDCメニューアイテムです。
     */

    //private BaseMenuItem fDCMenuItem = null;
    //v4-3-3 削除終了
    // IV-V1-2-1 削除開始
    ///**
    // * メーカ公開メニューアイテムです。
    // */
    //private BaseMenuItem makerOpenMenuItem = null;
    // IV-V1-2-1 削除終了
    /**
     * 履歴追加(手入力)メニューアイテムです。
     */
    private BaseMenuItem historyhandIntoMenuItem = null;

    /**
     * 履歴追加(イベント)メニューアイテムです。
     */
    private BaseMenuItem historyEventAddMenuItem = null;

    /**
     * 履歴変更メニューアイテムです。
     */
    private BaseMenuItem historyChgMenuItem = null;

    /**
     * 履歴削除メニューアイテムです。
     */
    private BaseMenuItem historyDelMenuItem = null;

    /**
     * 関連ファイルメニューアイテムです。
     */
    private BaseMenuItem relatedFileMenuItem = null;

    //v2_2-50追加開始
    /**
     * SC再引継ぎメニューアイテムです。
     */
    private BaseMenuItem scHikitsugiMenuItem = null;
    //v2_2-50追加終了

    /** *********************情報ボタンメニュー********************* */
    /**
     * 情報ポップアップメニューです。
     */
    private BasePopupMenu jyouhouPopupMenu = null;

    /**
     * 定間隔計測(設備)メニューアイテムです。
     */
    private BaseMenuItem tkskEquipmentMenuItem = null;

    /**
     * 定間隔計測(ビル)メニューアイテムです。
     */
    private BaseMenuItem tkskBilMenuItem = null;

    /**
     * 定間隔計測（蓄電池）メニューアイテムです。
     */
    private BaseMenuItem tkskCKDCMenuItem = null;

    /**
     * 定間隔計測（ＥＮＧ）メニューアイテムです。
     */
    private BaseMenuItem tkskENGMenuItem = null;

    /**
     * イベント履歴メニューアイテムです。
     */
    private BaseMenuItem eventHistoryMenuItem = null;

    // v4-3-2追加開始
    /**
     * 代替ユニット検索メニューアイテムです。
     */
    private BaseMenuItem trblSupportMenuItem = null;
    // v4-3-2追加終了

    /**
     * 運転状態メニューアイテムです。
     */
    private BaseMenuItem runjyoutaiMenuItem = null;

    /**
     * 地図情報メニューアイテムです。
     */
    private BaseMenuItem mapinfoMenuItem = null;

    /**
     * ビル情報メニューアイテムです。
     */
    private BaseMenuItem bilinfoMenuItem = null;

    /**
     * 設備情報メニューアイテムです。
     */
    private BaseMenuItem equipmentinfoMenuItem = null;
    // IV-V1-2-1 削除開始
    ///**
    // * 作業計画情報メニューアイテムです。
    // */
    //private BaseMenuItem sagyouPlaninfoMenuItem = null;

    ///**
    // * 周知連絡メニューアイテムです。
    // */
    //private BaseMenuItem syuuchiRennrakuMenuItem = null;
    // IV-V1-2-1 削除終了
    /**
     * ＣＡＤ情報表示メニューアイテムです。
     */
    private BaseMenuItem pCadMenuItem = null;

    /**
     * 災対機器情報メニューアイテムです。
     */
    private BaseMenuItem sdMachineinfoMenuItem = null;

    /**
     * 警報マスク一覧メニューアイテムです。
     */
    private BaseMenuItem warnningMaskListMenuItem = null;

    /**
     * 通信異常詳細メニューアイテムです。
     */
    private BaseMenuItem newsErrorsyousaiMenuItem = null;

    /**
     * 受電形態情報メニューアイテムです。
     */
    private BaseMenuItem teidenninfoMenuItem = null;

    /**
     * ＥＮＧ情報メニューアイテムです。
     */
    private BaseMenuItem eNGinfoMenuItem = null;

    /**
     * Ｂ系装置情報メニューアイテムです。
     */
    private BaseMenuItem bMachineinfoMenuItem = null;

    /**
     * マクロ警報情報メニューアイテムです。
     */
    private BaseMenuItem macroWarnninginfoMenuItem = null;

    /**
     * 計測情報メニューアイテムです。
     */
    private BaseMenuItem keisokuinfoMenuItem = null;

    /**
     * 診断情報メニューアイテムです。
     */
    private BaseMenuItem infoMenuItem = null;

    /** *********************連絡ボタンメニュー********************* */
    /**
     * 連絡ポップアップメニューです。
     */
    private BasePopupMenu rennrakuPopupMenu = null;

    /**
     * お客様連絡（設備）メニューアイテムです。
     */
    private BaseMenuItem custContactlistOfEquipMenuItem = null;

    /**
     * お客様連絡（ビル）メニューアイテムです。
     */
    private BaseMenuItem custContactListOfBillMenuItem = null;

    /**
     * 社内連絡メニューアイテムです。
     */
    private BaseMenuItem nttFFEContactListMenuItem = null;

    /**
     * 電力会社連絡メニューアイテムです。
     */
    private BaseMenuItem epcContactListMenuItem = null;

    /**
     * メーカ連絡メニューアイテムです。
     */
    private BaseMenuItem makerContactListMenuItem = null;

    /**
     * 連絡・配信メニューアイテムです。
     */
    private BaseMenuItem rennrakuPostMenuItem = null;

    /**
     * ダイアログです。
     */
    private BaseDialog dialog;

    /**
     * 初期処理フラグです。
     */
    private boolean initFlg = true;

    /**
     * 受取情報です。
     */
    private SupportInfoCP paramCP;

    /**
     * リクエスト情報です。
     */
    private SupportInfoReqBO reqBO;

    /**
     * 結果情報です。
     */
    private SupportInfoResBO resBO;

    /**
     * 対応基本情報です。
     */
    private SupportBasicOutputBO resData;

    /**
     * 対応履歴情報です。
     */
    private List historyList;

    /**
     * 対応IDです。
     */
    private long taiouId = NullValueConstants.LONG_NULL;

    /**
     * タイマー情報です。
     */
    private long timerValue = NullValueConstants.LONG_NULL;

    /**
     * タイマー取得済み情報です。
     */
    private boolean timerOKFlag = false;

    /**
     * タイマー実行制御フラグです。
     */
    private boolean timerONFlag = false;

    /**
     * ポップアップメニュー表示中個数です。
     */
    private int menuCount = 0;

    /**
     * チェックボックス選択個数です。
     */
    private int checkCount = 0;

    /**
     * 自動再表示タイマーです。
     */
    private Timer myTimer;

    /**
     * 自動再表示タイマータスクです。
     */
    private TimerTask refreshDisp = null;

    /**
     * スクロールバーの垂直位置保存用です。
     */
    protected int sbVertValue = 0;

    /**
     * スクロールバーの水平位置保存用です。
     */
    protected int sbHorizValue = 0;

    /**
     * 対応完了者情報です。
     */
    private SupportEndCP endInfoCp = null;

    /**
     * ダイアログの処理種別コードです。
     */
    private int dialogKind = 0;

    /**
     * ダイアログの処理種別コード（削除確認）です。
     */
    private static final int DIALOG_KIND_DEL = 1;

    /**
     * ダイアログの処理種別コード（メーカ公開中確認）です。
     */
    private static final int DIALOG_KIND_KEIHOU = 3;

    //v2_2-50追加開始
    /**
     * ダイアログ種別がＳＣ再引継ぎ確認ダイアログである事を示します。
     */
    private static final int DIALOG_KIND_SCHIKITSUGI = 6;

    /**
     * ダイアログ種別が画面終了時ダイアログである事を示します。
     */
    private static final int DIALOG_KIND_CLOSE = 9;
    //v2_2-50追加終了

    /**
     *  メニューアイテムの活性化状態です。
     */
    private boolean[][] menuItemEnable;

    /**
     *  チェックボックスのチェック状態です。
     */
    private Set chkBoxStatusSet;

    /**
     *  対応内容欄の隠しボタン状態です。
     */
    private Set hiddenBtnStatusSet;

    /**
     *  表示中状態フラグです。
     */
    private boolean displayOnFlg = false;

    //v2_2-50追加開始
    /**
     *  ＳＣ引継ぎ状態：引継ぎ済み
     */
    private static final int SC_HIKITSUGIZUMI = 1;

    /**
     *  ＳＣ引継ぎ状態：再引継ぎ
     */
    private static final int SC_SAIHIKITSUGI = 2;
    //v2_2-50追加終了

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
            = MessageHandlerUtil.getMessageHandlingHelper(SupportInfoCL.class);

    // IV-V1-2-1 追加開始
    /**
     *  中央揃え
     */
    private static final int CENTER = 0;
    
    /**
     * スクロールペインです。
     */
    private JScrollPane sPane;
    
    /**
     * 一覧表示用静止テーブルスクロールペイン
     */
    private JScrollPane staySPane;
    
    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SComTableRowGroupActionListener.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * セルに埋め込むボタンです。
     */
    private BaseButton button;

    /**
     * ボタンを設定した行グループです。
     */
    protected IBaseTableRowGroup group;

    /**
     * ポイント格納用です。
     */
    protected int pointInt = 0;

    /**
     * テーブルです。
     */
    private BaseTable table = null;

    /**
     * ボタン位置です。
     */
    int[] intJ = new int[10];

    /**
     * パネルの有り無しフラグです。
     */
    private boolean panelFlg = true;

    /**
     * 行を拡張した状態でボタンに表示されているテキストです。
     */
    public static final String NARROW_DOWN_TEXT = "▲";

    /**
     * 行を縮小した状態でボタンに表示されているテキストです。
     */
    public static final String OPEN_UP_TEXT = "▼";
    // IV-V1-2-1 追加終了
    
    /**
     * <p>[概 要] ダイアログのボタン押下結果を受けます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param answer ボタン押下結果
     */
    public void receiveDialogAnswer(int answer) {
        if (dialogKind != 0) {
            if (dialogKind == DIALOG_KIND_DEL) {
                if (answer == DialogConstants.YES_OPTION) {
                    execHistoryDel();
                }
            } else if (dialogKind == DIALOG_KIND_KEIHOU) {
                if (answer == DialogConstants.YES_OPTION) {
                    // 対応完了処理
                    doSupportEnd();
                }
            //v2_2-50変更開始
            //}
            } else if (dialogKind == DIALOG_KIND_SCHIKITSUGI) {
                // OKボタン押下時
                if (answer == DialogConstants.OK_OPTION) {
                    // SC再引継ぎ処理
                    scHikitsugiRedo();
                }
            } else if (dialogKind == DIALOG_KIND_CLOSE) {
                //画面を閉じます。
                closeActionPerformed();
            }
            //v2_2-50変更終了
        } else {
            if ((answer == DialogConstants.YES_OPTION || answer == DialogConstants.OK_OPTION)
                    && initFlg) {
                //画面を閉じます。
                closeActionPerformed();
            }
        }
        initFlg = false;
        dialogKind = 0;
    }

    /**
     * <p>[概 要] 画面タイトルを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 画面タイトル
     */
    public String getTitle() {
        return FUNCTION_NAME;
    }

    /**
     * <p>[概 要] 画面終了時に呼ばれます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void closeActionPerformed() {

        //スレッドを終了させます。
        if (refreshDisp != null) {
            refreshDisp.cancel();
            refreshDisp = null;
        }
        if (myTimer != null) {
            myTimer.cancel();
            myTimer = null;
        }

        // 起動中情報をクリア
        if (taiouId != NullValueConstants.LONG_NULL) {
            Long key = new Long(taiouId);
            if (taiouIdMap.containsKey(key)) {
                taiouIdMap.remove(key);
            }
        }
        // フレームを破棄
        dispose();
    }

    /**
     * <p>[概 要] 画面間パラメータを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newParameter 画面間パラメータ
     */
    public void receiveParameter(Object newParameter) {
        receiveParameter(null, newParameter);
    }

    /**
     * <p>[概 要] 画面間パラメータを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newParentFrame 親画面
     * @param newParameter 画面間パラメータ
     */
    public void receiveParameter(AbstractFrame newParentFrame,
            Object newParameter) {

        if (newParameter != null) {
            paramCP = (SupportInfoCP) newParameter;

            taiouId = paramCP.getTaiouId();
            if (checkTaiouIdUsed(this)) {
                throw new IllegalArgumentException("既に起動中...");
            }
            initFlg = true;
            getInitData(true);

            //ボタン活性
            button1.setEnabled(true);
            button2.setEnabled(true);
            // IV-V1-2-3 削除行
            //button3.setEnabled(true);
            // IV-V1-2-3 追加行
            button8.setEnabled(true);
            button4.setEnabled(true);
            button5.setEnabled(true);
            button6.setEnabled(true);
        }
    }

    /**
     * <p>[概 要] 対応基本ID表示中をチェックします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param cl 画面インスタンス
     * @return 起動中フラグ
     */
    private static boolean checkTaiouIdUsed(SupportInfoCL cl) {
        boolean result = false;
        if (cl != null  && cl.taiouId != NullValueConstants.LONG_NULL) {
            Long key = new Long(cl.taiouId);
            if (taiouIdMap.containsKey(key)) {
                cl.taiouId = NullValueConstants.LONG_NULL;
                SupportInfoCL theCL = (SupportInfoCL) taiouIdMap.get(key);
                theCL.toFront();
                result = true;
                cl.closeActionPerformed();
            } else {
                taiouIdMap.put(key, cl);
            }
        }
        return result;
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param iconifiedFlag フラグ
     */
    protected SupportInfoCL(boolean iconifiedFlag) {
        super(iconifiedFlag);
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public SupportInfoCL() {
        super(true);
        initialize();
    }

    /**
     * <p>[概 要] 初期処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void initialize() {
        // 機能IDを設定
        this.setFunctionId(FUNCTION_ID);

        // タイトル
        this.setTitle(FUNCTION_NAME);

        // 実行時及び本番環境ではコメントアウト(VisualEditor編集用)
        // this.setBounds(0, 0, 990, 690);
        // 実行時及び本番環境ではコメント解除(実行時及び本番環境用)
        // IV-V1-2-1 変更行
        // this.setBounds(ClientUtil.getKeepRectangle(FUNCTION_ID, 990, 685));
        this.setBounds(ClientUtil.getKeepRectangle(FUNCTION_ID, 990 + GraphicsUtil.WINDOW_MARGIN_RIGHT + GraphicsUtil.WINDOW_MARGIN_LEFT, 685 + GraphicsUtil.WINDOW_MARGIN_TOP + GraphicsUtil.WINDOW_MARGIN_BOTTOM));
        this.setContentPane(getMainPanel());

        //フォーカストラヴァーサルポリシーを生成
        BaseFocusTraversalPolicy order = new BaseFocusTraversalPolicy();
        //フォーカスオーダーを設定
        order.addOrderComponent(getButton1());
        order.addOrderComponent(getButton2());
        // IV-V1-2-3 削除行
        //order.addOrderComponent(getButton3());
        // IV-V1-2-3 追加行
        order.addOrderComponent(getButton8());
        order.addOrderComponent(getButton4());
        order.addOrderComponent(getButton5());
        order.addOrderComponent(getButton6());
        order.addOrderComponent(getButton7());

        this.setFocusTraversalPolicy(order);

        //ボタン非活性
        button1.setEnabled(false);
        button2.setEnabled(false);
        // IV-V1-2-3 削除行
        //button3.setEnabled(false);
        // IV-V1-2-3 追加行
        button8.setEnabled(false);
        button4.setEnabled(false);
        button5.setEnabled(false);
        button6.setEnabled(false);

    }

    /**
     * <p>[概 要] リクエストＢＯを作成します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void setReqBO() {
        // リクエストＢＯを作成
        reqBO = new SupportInfoReqBO();

        // メッセージIDをセットする
        reqBO.setMessageId(MESSAGE_ID);

        // 東西ＯＰＣ識別ＣＤをセット
        reqBO.setOpcSbtCd(paramCP.getOpcSbtCd());
        // 検索種別をセット
        reqBO.setSearchMode(SupportInfoReqBO.SEARCH_MODE_DETAIL);
        // 操作要求種別をセット
        reqBO.setReqSbtCd(SupportInfoReqBO.REQ_SBT_SEARCH);

        // タイマー値取得フラグをセット
        String srchType = "1000111111";
        if (timerOKFlag) {
            srchType = "0000111111";
        }
        reqBO.setSrchType(srchType);

        // 対応基本IDです。
        reqBO.setTaiouIdList(new long[]{taiouId});
        // 検索条件ＢＯ
        SupportInfoSearchBO srchBO = new SupportInfoSearchBO();

        // ブロック支店CDです。
        srchBO.setSitenCd(paramCP.getSitenCd());

        // 県域支店CDです。
        srchBO.setEigyoCd(paramCP.getEigyoCd());

        // サービスセンタCDです。
        srchBO.setScCd(paramCP.getScCd());

        // ビルIDです。
        srchBO.setBillId(paramCP.getBillId());

        // 監視装置IDです。
        srchBO.setSotiId(paramCP.getSotiId());

        // CWK2-0053 SI4 追加開始
        // 警報IDです。
        srchBO.setKeihoId(paramCP.getKeihoId());
        // CWK2-0053 SI4 追加終了

        reqBO.setSearchBO(srchBO);

        // 処理区分をセット
        reqBO.setDesisionType(AbstractSupportRequestMsgBO.DESISION_TYPE_P_1);

        // 送信元機能名をセット
        reqBO.setSenderFunctionId(FUNCTION_ID);
        reqBO.setSenderFunctionName(FUNCTION_NAME);
    }

    /**
     * <p>[概 要] 初期データを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param dialogFlg ダイアログ表示フラグ
     */
    private void getInitData(boolean dialogFlg) {

        // リクエストＢＯ作成
        setReqBO();
        // 再表示ボタン不活性
        button6.setEnabled(false);

        // 初期表示処理を非同期で行うスレッド
        SupportInfoEventThread thrd = new SupportInfoEventThread(this, reqBO, true, dialogFlg);
        thrd.start();
    }

    /**
     * <p>[概 要] 自動再表示データを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void getReDisplayData() {
        // 画面はもう既に消した場合
        if (!this.isDisplayable()) {
            return;
        }
        // 表示中じゃなく、画面がモーダル化している場合、タイマーを再作成
        if ((!this.isEnabled() || menuCount != 0)) {
            if (!displayOnFlg) {
                doRefreshDisplay();
            }
            return;
        }
        // 表示中ならば、再表示を要求しない。
        if (setDisplayOn(true)) {
            return;
        }

        // リクエストＢＯ作成
        setReqBO();
        // 再表示ボタン不活性
        button6.setEnabled(false);
        showStatusBar(REFLESH_IN_DOING);
        timerONFlag = true;

        // 初期表示処理を非同期で行うスレッド
        SupportInfoEventThread thrd = new SupportInfoEventThread(this, reqBO, true, false);
        thrd.start();
    }

    /**
     * <p>[概 要] 権限チェック結果を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param historyBO 履歴データ
     * @return 権限チェック結果
     */
    private boolean checkAuth(SupportHistoryOutputBO historyBO) {
        boolean result = false;
        try {
            result = SComScAuthorityJudge.judge(historyBO.getHaUserkbnCd(),
                    historyBO.getHaSitenCd(),
                    NullValueConstants.INT_NULL,
                    ClientCommonInfo.getInstance().getUserKbnCd(),
                    ClientCommonInfo.getInstance().getSitenCd() == null ? NullValueConstants.INT_NULL
                            : ClientCommonInfo.getInstance().getSitenCd()[0],
                            SComSupportBasicEntryBO.CALL_ORIGIN_INDIVIDUAL);
        } catch (Exception e) {
            result = false;
        }
        return result;
    }

    /**
     * <p>[概 要] 対応完了処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param endInfCP 対応完了者情報
     */
    public void inputSupportEndInfoCallBack(SupportEndCP endInfCP) {
        endInfoCp = endInfCP;
        // 権限チェックしない。
        checkKeizoku();
    }

    /**
     * <p>[概 要] 対応完了処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void doSupportEnd() {
        // リクエストＢＯを作成
        reqBO = new SupportInfoReqBO();

        // メッセージIDをセットする
        reqBO.setMessageId(MESSAGE_ID);

        // 東西ＯＰＣ識別ＣＤをセット
        reqBO.setOpcSbtCd(paramCP.getOpcSbtCd());
        // 検索種別をセット
        reqBO.setSearchMode(SupportInfoReqBO.SEARCH_MODE_DETAIL);
        // 操作要求種別をセット
        reqBO.setReqSbtCd(SupportInfoReqBO.REQ_SBT_SEARCH);

        // タイマー値取得フラグをセット
        String srchType = "0000111111";
        reqBO.setSrchType(srchType);

        // 対応基本IDです。
        SupportInfoSearchBO srchBO = new SupportInfoSearchBO();
        reqBO.setTaiouIdList(new long[]{taiouId});

        // ブロック支店CDです。
        srchBO.setSitenCd(paramCP.getSitenCd());

        // 県域支店CDです。
        srchBO.setEigyoCd(paramCP.getEigyoCd());

        // サービスセンタCDです。
        srchBO.setScCd(paramCP.getScCd());

        // ビルIDです。
        srchBO.setBillId(paramCP.getBillId());

        // 監視装置IDです。
        srchBO.setSotiId(paramCP.getSotiId());

        // CWK2-0053 SI4 追加開始
        // 警報IDです。
        srchBO.setKeihoId(paramCP.getKeihoId());
        // CWK2-0053 SI4 追加終了

        reqBO.setSearchBO(srchBO);

        // 対応完了者情報設定
        reqBO.setTaiouEndKnm(endInfoCp.getTaiouEndKnm());
        reqBO.setTaiouEndBnm(endInfoCp.getTaiouEndBnm());
        reqBO.setTaiouEndNm(endInfoCp.getTaiouEndNm());

        // 処理区分をセット
        reqBO.setDesisionType(AbstractSupportRequestMsgBO.DESISION_TYPE_P_2);
        reqBO.setReqSbtCd(SupportInfoReqSbtCdConstants.FIN);

        // 送信元機能名をセット
        reqBO.setSenderFunctionId(FUNCTION_ID);
        reqBO.setSenderFunctionName(FUNCTION_NAME);

        SupportBasicOutputBO[] taiouDataList = new SupportBasicOutputBO[1];
        taiouDataList[0] = new SupportBasicOutputBO();
        taiouDataList[0].setTaiouId(resData.getTaiouId());
        taiouDataList[0].setTaiouNo(resData.getTaiouNo());
        taiouDataList[0].setSitenCd(resData.getSitenCd());
        taiouDataList[0].setSitenRid(resData.getSitenRid());
        taiouDataList[0].setEigyoCd(resData.getEigyoCd());
        taiouDataList[0].setEigyoRid(resData.getEigyoRid());
        taiouDataList[0].setScCd(resData.getScCd());
        taiouDataList[0].setScRid(resData.getScRid());
        taiouDataList[0].setBillId(resData.getBillId());
        taiouDataList[0].setBillRid(resData.getBillRid());
        //CWK2-0027MA 修正開始
        //taiouDataList[0].setBillTaNm(resData.getBillTaNm());
        taiouDataList[0].setBillTaNm(cnvStringNmtoNullHand(resData.getBillTaNm()));
        //CWK2-0027MA 修正終了
        //CWK2-0027MA 追加開始
        taiouDataList[0].setSisnkaiCd(resData.getSisnkaiCd());
        taiouDataList[0].setSisnkaiBkRid(resData.getSisnkaiBkRid());
        taiouDataList[0].setFloorCd(resData.getFloorCd());
        taiouDataList[0].setFloorTaNm(cnvStringNmtoNullHand(resData.getFloorTaNm()));
        taiouDataList[0].setSotiId(resData.getSotiId());
        taiouDataList[0].setKsouchiRid(resData.getKsouchiRid());
        taiouDataList[0].setTaiouSotNm(cnvStringNmtoNullHand(resData.getTaiouSotNm()));
        taiouDataList[0].setSisnkaiSotaCd(resData.getSisnkaiSotaCd());
        taiouDataList[0].setSisnkaiSoRid(resData.getSisnkaiSoRid());
        taiouDataList[0].setSisnjgshCd(resData.getSisnjgshCd());
        taiouDataList[0].setSisnjgshRid(resData.getSisnjgshRid());
        taiouDataList[0].setSisnkaiTaNm(cnvStringNmtoNullHand(resData.getSisnkaiTaNm()));
        taiouDataList[0].setKeihouTaNm(cnvStringNmtoNullHand(resData.getKeihouTaNm()));
        taiouDataList[0].setTaioubunruiNm(cnvStringNmtoNullHand(resData.getTaioubunruiNm()));
        taiouDataList[0].setKeihousbtNm(cnvStringNmtoNullHand(resData.getKeihousbtNm()));
        //CWK2-0027MA 追加終了
        reqBO.setTaiouDataList(taiouDataList);

        // 初期表示処理を非同期で行うスレッド
        SupportInfoEventThread thrd = new SupportInfoEventThread(this, reqBO);
        thrd.start();

        // 対応完了者情報保存
        CacheObject co = CacheObject.getInstance();
        co.setAttribute(TAIOU_END_BO, endInfoCp);
    }

    /**
     * <p>[概 要] 履歴削除処理の確認を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void showDelConFirmDialog() {
        //確認メッセージを表示します。
        SimpleDateFormat sdf = new SimpleDateFormat("MM'/'dd' 'HH':'mm");
        dialog = BaseDialog.createDialog(this,
                FUNCTION_NAME,
                sdf.format(new Date()),
                DialogConstants.BUTTON_KIND_YESNO,
                DialogConstants.MESSAGE_KIND_QUESTION,
                HISTORY_DEL_CONFIRM,
                new String[] {"対応履歴削除"});

        // ダイアログを表示します。
        dialog.showDialog();
    }

    /**
     * <p>[概 要] メーカ公開チェックを行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void checkKeizoku() {
        // メーカ公開チェック
        //CWK2-0103MA 修正開始
        //if (resData.getKeizokuFlg() == KeizokuFlgConstants.ON
        //        || resData.getJohosbtFlg() == JohoSbtFlgConstants.FLAG_ON) {
        if (resData.getJohosbtFlg() == JohoSbtFlgConstants.FLAG_ON) {
        //CWK2-0103MA 修正終了
            SimpleDateFormat sdf = new SimpleDateFormat("MM'/'dd' 'HH':'mm");
            dialog = BaseDialog.createDialog(this,
                    FUNCTION_NAME,
                    sdf.format(new Date()),
                    DialogConstants.BUTTON_KIND_YESNO,
                    DialogConstants.MESSAGE_KIND_QUESTION,
                    ALARM_EXIST_WARNING);

            // ダイアログを表示します。
            dialogKind = DIALOG_KIND_KEIHOU;
            dialog.showDialog();
        } else {
            doSupportEnd();
        }
    }

    /**
     * <p>[概 要] 再対応処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void execSupportRedo() {

        // リクエストＢＯを作成
        reqBO = new SupportInfoReqBO();

        // メッセージIDをセットする
        reqBO.setMessageId(MESSAGE_ID);

        // 東西ＯＰＣ識別ＣＤをセット
        reqBO.setOpcSbtCd(paramCP.getOpcSbtCd());
        // 検索種別をセット
        reqBO.setSearchMode(SupportInfoReqBO.SEARCH_MODE_DETAIL);
        // 操作要求種別をセット
        reqBO.setReqSbtCd(SupportInfoReqBO.REQ_SBT_SEARCH);

        // タイマー値取得フラグをセット
        String srchType = "0000111111";
        reqBO.setSrchType(srchType);

        // 対応基本IDです。
        SupportInfoSearchBO srchBO = new SupportInfoSearchBO();
        reqBO.setTaiouIdList(new long[]{taiouId});
        // 対応基本番号です。
        reqBO.setTaiouNoList(new String[]{resData.getTaiouNo()});
        // ブロック支店CDです。
        srchBO.setSitenCd(paramCP.getSitenCd());

        // 県域支店CDです。
        srchBO.setEigyoCd(paramCP.getEigyoCd());

        // サービスセンタCDです。
        srchBO.setScCd(paramCP.getScCd());

        // ビルIDです。
        srchBO.setBillId(paramCP.getBillId());

        // 監視装置IDです。
        srchBO.setSotiId(paramCP.getSotiId());

        // CWK2-0053 SI4 追加開始
        // 警報ID
        srchBO.setKeihoId(paramCP.getKeihoId());
        // CWK2-0053 SI4 追加終了

        reqBO.setSearchBO(srchBO);

        // 処理区分をセット
        reqBO.setDesisionType(AbstractSupportRequestMsgBO.DESISION_TYPE_P_2);
        reqBO.setReqSbtCd(SupportInfoReqSbtCdConstants.RESET);

        // 送信元機能名をセット
        reqBO.setSenderFunctionId(FUNCTION_ID);
        reqBO.setSenderFunctionName(FUNCTION_NAME);

        SupportBasicOutputBO[] taiouDataList = new SupportBasicOutputBO[1];
        taiouDataList[0] = new SupportBasicOutputBO();
        taiouDataList[0].setTaiouId(resData.getTaiouId());
        taiouDataList[0].setTaiouNo(resData.getTaiouNo());
        taiouDataList[0].setSitenCd(resData.getSitenCd());
        taiouDataList[0].setSitenRid(resData.getSitenRid());
        taiouDataList[0].setEigyoCd(resData.getEigyoCd());
        taiouDataList[0].setEigyoRid(resData.getEigyoRid());
        taiouDataList[0].setScCd(resData.getScCd());
        taiouDataList[0].setScRid(resData.getScRid());
        taiouDataList[0].setBillId(resData.getBillId());
        taiouDataList[0].setBillRid(resData.getBillRid());
        //CWK2-0027MA 修正開始
        //taiouDataList[0].setBillTaNm(resData.getBillTaNm());
        taiouDataList[0].setBillTaNm(cnvStringNmtoNullHand(resData.getBillTaNm()));
        //CWK2-0027MA 修正終了
        //CWK2-0027MA 追加開始
        taiouDataList[0].setSisnkaiCd(resData.getSisnkaiCd());
        taiouDataList[0].setSisnkaiBkRid(resData.getSisnkaiBkRid());
        taiouDataList[0].setFloorCd(resData.getFloorCd());
        taiouDataList[0].setFloorTaNm(cnvStringNmtoNullHand(resData.getFloorTaNm()));
        taiouDataList[0].setSotiId(resData.getSotiId());
        taiouDataList[0].setKsouchiRid(resData.getKsouchiRid());
        taiouDataList[0].setTaiouSotNm(cnvStringNmtoNullHand(resData.getTaiouSotNm()));
        taiouDataList[0].setSisnkaiSotaCd(resData.getSisnkaiSotaCd());
        taiouDataList[0].setSisnkaiSoRid(resData.getSisnkaiSoRid());
        taiouDataList[0].setSisnjgshCd(resData.getSisnjgshCd());
        taiouDataList[0].setSisnjgshRid(resData.getSisnjgshRid());
        taiouDataList[0].setSisnkaiTaNm(cnvStringNmtoNullHand(resData.getSisnkaiTaNm()));
        taiouDataList[0].setKeihouTaNm(cnvStringNmtoNullHand(resData.getKeihouTaNm()));
        taiouDataList[0].setTaioubunruiNm(cnvStringNmtoNullHand(resData.getTaioubunruiNm()));
        taiouDataList[0].setKeihousbtNm(cnvStringNmtoNullHand(resData.getKeihousbtNm()));
        //CWK2-0027MA 追加終了
        reqBO.setTaiouDataList(taiouDataList);

        // 初期表示処理を非同期で行うスレッド
        SupportInfoEventThread thrd = new SupportInfoEventThread(this, reqBO);
        thrd.start();
    }

    //CWK2-0141SP 追加開始
    /**
     * <p>[概 要] ＯＰＣ更新処理機能を呼び出します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0141SP対応により追加。</p>
     * @param opcKbn ＯＰＣ更新フラグ
     */
    private void supportOpcChange(int opcKbn) {
        // リクエストＢＯ作成
        setReqBO();

        SupportOpcChangeBO bo = new SupportOpcChangeBO();

        // ＯＰＣ更新情報の設定を行う。
        bo.setTaiouId(resData.getTaiouId());
        bo.setOpsDispKbn(opcKbn);
        bo.setTaiouOpcSbtCd(resData.getOpssbtCd());

        SupportOpcChangeUtil.changeTaiouOpc(bo, this);
    }
    //CWK2-0141SP 追加終了

    /**
     * <p>[概 要] 履歴削除処理の確認を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void conFirmHistoryDel() {
        // 権限チェックをします。
        dialogKind = DIALOG_KIND_DEL;
        showDelConFirmDialog();
    }

    /**
     * <p>[概 要] 履歴削除処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void execHistoryDel() {

        // リクエストＢＯを作成
        reqBO = new SupportInfoReqBO();

        // メッセージIDをセットする
        reqBO.setMessageId(MESSAGE_ID);

        // 東西ＯＰＣ識別ＣＤをセット
        reqBO.setOpcSbtCd(paramCP.getOpcSbtCd());
        // 検索種別をセット
        reqBO.setSearchMode(SupportInfoReqBO.SEARCH_MODE_DETAIL);
        // 操作要求種別をセット
        reqBO.setReqSbtCd(SupportInfoReqBO.REQ_SBT_SEARCH);

        // タイマー値取得フラグをセット
        String srchType = "0000111111";
        reqBO.setSrchType(srchType);

        // 対応基本IDです。
        reqBO.setTaiouIdList(new long[]{taiouId});
        SupportInfoSearchBO srchBO = new SupportInfoSearchBO();

        // ブロック支店CDです。
        srchBO.setSitenCd(paramCP.getSitenCd());

        // 県域支店CDです。
        srchBO.setEigyoCd(paramCP.getEigyoCd());

        // サービスセンタCDです。
        srchBO.setScCd(paramCP.getScCd());

        // ビルIDです。
        srchBO.setBillId(paramCP.getBillId());

        // 監視装置IDです。
        srchBO.setSotiId(paramCP.getSotiId());

        // CWK2-0053 SI4 追加開始
        // 警報IDです。
        srchBO.setKeihoId(paramCP.getKeihoId());
        // CWK2-0053 SI4 追加終了

        reqBO.setSearchBO(srchBO);

        // 対応履歴ID
        List dataList = new ArrayList();
        boolean[] idx = getSelectedIndex();
        for (int i = 0; i < idx.length; i++) {
            if (idx[i]) {
                dataList.add(historyList.get(i));
            }
        }
        long[] taiouRids = new long[dataList.size()];
        SupportBasicOutputBO[] taiouDataList = new SupportBasicOutputBO[dataList.size()];
        for (int i = 0; i < dataList.size(); i++) {
            taiouRids[i] = ((SupportHistoryOutputBO) dataList.get(i)).getTaiouRid();
            taiouDataList[i] = new SupportBasicOutputBO();
            //エリアが設定されている場合は履歴情報からセットします。
            if (((SupportHistoryOutputBO) dataList.get(i)).getSitenCd() != NullValueConstants.INT_NULL) {
                taiouDataList[i].setTaiouId(((SupportHistoryOutputBO) dataList.get(i)).getTaiouId());
                taiouDataList[i].setTaiouRid(((SupportHistoryOutputBO) dataList.get(i)).getTaiouRid());
                taiouDataList[i].setSitenCd(((SupportHistoryOutputBO) dataList.get(i)).getSitenCd());
                taiouDataList[i].setSitenRid(((SupportHistoryOutputBO) dataList.get(i)).getSitenRid());
                taiouDataList[i].setEigyoCd(((SupportHistoryOutputBO) dataList.get(i)).getEigyoCd());
                taiouDataList[i].setEigyoRid(((SupportHistoryOutputBO) dataList.get(i)).getEigyoRid());
                taiouDataList[i].setScCd(((SupportHistoryOutputBO) dataList.get(i)).getScCd());
                taiouDataList[i].setScRid(((SupportHistoryOutputBO) dataList.get(i)).getScRid());
                taiouDataList[i].setBillId(((SupportHistoryOutputBO) dataList.get(i)).getBillId());
                taiouDataList[i].setBillRid(((SupportHistoryOutputBO) dataList.get(i)).getBillRid());
                //CWK2-0027MA 修正開始
                //taiouDataList[i].setBillTaNm(((SupportHistoryOutputBO) dataList.get(i)).getBillTaNm());
                taiouDataList[i].setBillTaNm(
                        cnvStringNmtoNullHand(((SupportHistoryOutputBO) dataList.get(i)).getBillTaNm()));
                //CWK2-0027MA 修正終了
                //CWK2-0027MA 追加開始
                taiouDataList[i].setSisnkaiCd(((SupportHistoryOutputBO) dataList.get(i)).getSisnkaiBkCd());
                taiouDataList[i].setSisnkaiBkRid(((SupportHistoryOutputBO) dataList.get(i)).getSisnkaiBkRid());
                taiouDataList[i].setFloorCd(((SupportHistoryOutputBO) dataList.get(i)).getFloorCd());
                taiouDataList[i].setFloorTaNm(
                        cnvStringNmtoNullHand(((SupportHistoryOutputBO) dataList.get(i)).getFloorTaNm()));
                taiouDataList[i].setSotiId(((SupportHistoryOutputBO) dataList.get(i)).getSotiId());
                taiouDataList[i].setKsouchiRid(((SupportHistoryOutputBO) dataList.get(i)).getKsouchiRid());
                taiouDataList[i].setTaiouSotNm(
                        cnvStringNmtoNullHand(((SupportHistoryOutputBO) dataList.get(i)).getTaiouSotNm()));
                taiouDataList[i].setSisnkaiSotaCd(((SupportHistoryOutputBO) dataList.get(i)).getSisnkaiSotaCd());
                taiouDataList[i].setSisnkaiSoRid(((SupportHistoryOutputBO) dataList.get(i)).getSisnkaiSoRid());
                taiouDataList[i].setSisnjgshCd(((SupportHistoryOutputBO) dataList.get(i)).getSisnjgshCd());
                taiouDataList[i].setSisnjgshRid(((SupportHistoryOutputBO) dataList.get(i)).getSisnjgshRid());
                taiouDataList[i].setSisnkaiTaNm(
                        cnvStringNmtoNullHand(((SupportHistoryOutputBO) dataList.get(i)).getSisnkaiTaNm()));
                taiouDataList[i].setKeihouTaNm(
                        cnvStringNmtoNullHand(((SupportHistoryOutputBO) dataList.get(i)).getKeihouTaNm()));
                taiouDataList[i].setTaioubunruiNm(
                        cnvStringNmtoNullHand(((SupportHistoryOutputBO) dataList.get(i)).getTaioubunruiNm()));
                taiouDataList[i].setKeihousbtNm(
                        cnvStringNmtoNullHand(((SupportHistoryOutputBO) dataList.get(i)).getKeihousbtNm()));
                taiouDataList[i].setTaiouNo(resData.getTaiouNo());
                //CWK2-0027MA 追加終了
            } else {
                //エリアが設定されていない場合、対応基本情報からセットします。
                taiouDataList[i].setTaiouId(resData.getTaiouId());
                //CWK2-0027MA 修正開始
                //taiouDataList[i].setTaiouRid(resData.getTaiouRid());
                taiouDataList[i].setTaiouRid(((SupportHistoryOutputBO) dataList.get(i)).getTaiouRid());
                //CWK2-0027MA 修正終了
                taiouDataList[i].setTaiouNo(resData.getTaiouNo());
                taiouDataList[i].setSitenCd(resData.getSitenCd());
                taiouDataList[i].setSitenRid(resData.getSitenRid());
                taiouDataList[i].setEigyoCd(resData.getEigyoCd());
                taiouDataList[i].setEigyoRid(resData.getEigyoRid());
                taiouDataList[i].setScCd(resData.getScCd());
                taiouDataList[i].setScRid(resData.getScRid());
                taiouDataList[i].setBillId(resData.getBillId());
                taiouDataList[i].setBillRid(resData.getBillRid());
                //CWK2-0027MA 修正開始
                //taiouDataList[i].setBillTaNm(resData.getBillTaNm());
                taiouDataList[i].setBillTaNm(cnvStringNmtoNullHand(resData.getBillTaNm()));
                //CWK2-0027MA 修正終了
                //CWK2-0027MA 追加開始
                taiouDataList[i].setSisnkaiCd(resData.getSisnkaiCd());
                taiouDataList[i].setSisnkaiBkRid(resData.getSisnkaiBkRid());
                taiouDataList[i].setFloorCd(resData.getFloorCd());
                taiouDataList[i].setFloorTaNm(cnvStringNmtoNullHand(resData.getFloorTaNm()));
                taiouDataList[i].setSotiId(resData.getSotiId());
                taiouDataList[i].setKsouchiRid(resData.getKsouchiRid());
                taiouDataList[i].setTaiouSotNm(cnvStringNmtoNullHand(resData.getTaiouSotNm()));
                taiouDataList[i].setSisnkaiSotaCd(resData.getSisnkaiSotaCd());
                taiouDataList[i].setSisnkaiSoRid(resData.getSisnkaiSoRid());
                taiouDataList[i].setSisnjgshCd(resData.getSisnjgshCd());
                taiouDataList[i].setSisnjgshRid(resData.getSisnjgshRid());
                taiouDataList[i].setSisnkaiTaNm(cnvStringNmtoNullHand(resData.getSisnkaiTaNm()));
                taiouDataList[i].setKeihouTaNm(cnvStringNmtoNullHand(resData.getKeihouTaNm()));
                taiouDataList[i].setTaioubunruiNm(cnvStringNmtoNullHand(resData.getTaioubunruiNm()));
                taiouDataList[i].setKeihousbtNm(cnvStringNmtoNullHand(resData.getKeihousbtNm()));
                //CWK2-0027MA 追加終了
            }
        }
        reqBO.setTaiouRidList(taiouRids);
        reqBO.setTaiouDataList(taiouDataList);

        // 処理区分をセット
        reqBO.setDesisionType(AbstractSupportRequestMsgBO.DESISION_TYPE_P_2);
        reqBO.setReqSbtCd(SupportInfoReqSbtCdConstants.DELETE_R);

        // 送信元機能名をセット
        reqBO.setSenderFunctionId(FUNCTION_ID);
        reqBO.setSenderFunctionName(FUNCTION_NAME);

        // 初期表示処理を非同期で行うスレッド
        SupportInfoEventThread thrd = new SupportInfoEventThread(this, reqBO);
        thrd.start();
    }

    /**
     * <p>[概 要] SC再引継ぎ処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] v2_2-50 追加</p>
     */
    private void scHikitsugiRedo() {
        // リクエストＢＯを作成
        reqBO = new SupportInfoReqBO();

        // メッセージIDをセットする
        reqBO.setMessageId(MESSAGE_ID);

        // 東西ＯＰＣ識別ＣＤをセット
        reqBO.setOpcSbtCd(paramCP.getOpcSbtCd());

        // 操作要求種別をセット
        //CW22-0176SI修正行
        //reqBO.setReqSbtCd(SupportInfoReqSbtCdConstants.SC_UPDATE);
        reqBO.setReqSbtCd(SupportInfoReqSbtCdConstants.UPDATE);

        // 処理区分をセット
        reqBO.setDesisionType(AbstractSupportRequestMsgBO.DESISION_TYPE_P_2);

        // 送信元機能名をセット
        reqBO.setSenderFunctionId(FUNCTION_ID);
        reqBO.setSenderFunctionName(FUNCTION_NAME);

        //対応基本情報をセット
        SupportBasicOutputBO[] taiouDataList = new SupportBasicOutputBO[1];
        taiouDataList[0] = new SupportBasicOutputBO();

        // CW22-0202SI 修正開始
        //taiouDataList[0].setTaiouId(resData.getTaiouId());
        //taiouDataList[0].setTaiouNo(resData.getTaiouNo());
        //taiouDataList[0].setSitenCd(resData.getSitenCd());
        //taiouDataList[0].setSitenRid(resData.getSitenRid());
        //taiouDataList[0].setEigyoCd(resData.getEigyoCd());
        //taiouDataList[0].setEigyoRid(resData.getEigyoRid());
        //taiouDataList[0].setScCd(resData.getScCd());
        //taiouDataList[0].setScRid(resData.getScRid());
        //taiouDataList[0].setScHikitugiFlg(SC_SAIHIKITSUGI);
        //taiouDataList[0].setBillId(resData.getBillId());
        //taiouDataList[0].setBillRid(resData.getBillRid());
        //taiouDataList[0].setBillTaNm(cnvStringNmtoNullHand(resData.getBillTaNm()));
        //taiouDataList[0].setSisnkaiCd(resData.getSisnkaiCd());
        //taiouDataList[0].setSisnkaiBkRid(resData.getSisnkaiBkRid());
        //taiouDataList[0].setFloorCd(resData.getFloorCd());
        //taiouDataList[0].setFloorTaNm(cnvStringNmtoNullHand(resData.getFloorTaNm()));
        //taiouDataList[0].setSotiId(resData.getSotiId());
        //taiouDataList[0].setKsouchiRid(resData.getKsouchiRid());
        //taiouDataList[0].setTaiouSotNm(cnvStringNmtoNullHand(resData.getTaiouSotNm()));
        //taiouDataList[0].setSisnjgshCd(resData.getSisnjgshCd());
        //taiouDataList[0].setSisnjgshRid(resData.getSisnjgshRid());
        //taiouDataList[0].setSisnkaiTaNm(cnvStringNmtoNullHand(resData.getSisnkaiTaNm()));
        //taiouDataList[0].setKeihouTaNm(cnvStringNmtoNullHand(resData.getKeihouTaNm()));
        //taiouDataList[0].setTaioubunruiNm(cnvStringNmtoNullHand(resData.getTaioubunruiNm()));
        //taiouDataList[0].setKeihousbtNm(cnvStringNmtoNullHand(resData.getKeihousbtNm()));
        taiouDataList[0].setTaiouId(resData.getTaiouId());
        taiouDataList[0].setScHikitugiFlg(SC_SAIHIKITSUGI);
        // CW22-0202SI 修正終了

        reqBO.setTaiouDataList(taiouDataList);

        //初期表示処理を非同期で行うスレッド
        SComEventThread thrd = new SComEventThread(this, reqBO, true);
        thrd.start();
    }

    /**
     * <p>[概要]サーバからのメッセージ受信通知を受けます。</p>
     * <p>[詳細]特にありません。</p>
     * <p>[備考]特にありません。</p>
     * @param message メッセージ。
     */
    public void receiveMessage(ICsMessage message) {
        if (message != null) {
            String errCd = ((SupportInfoResBO) message).getDialogMessageId();
            String errMsg = ((SupportInfoResBO) message).getDialogMessage();
            if (((SupportInfoResBO) message).isProcessResultError()) {
                //CW22-7019SI修正開始
                //if (SEARCH_RESULT_ZERO.equals(errCd) || SEARCH_RESULT_DELETED.equals(errCd)
                //|| KEIHO_RESULT_ZERO.equals(errCd) {
                if (SEARCH_RESULT_ZERO.equals(errCd) || SEARCH_RESULT_DELETED.equals(errCd)
                        || KEIHO_RESULT_ZERO.equals(errCd)) {
                //CW22-7019SI修正終了
                    // CWK2-0108PT2 修正開始
//                    if (!initFlg && timerONFlag) {
//                        // 画面をクリアします。
//                        SwingUtilities.invokeLater(new Runnable() {
//                            public void run() {
//                                clearDisplayInfo();
//                            }
//                        });
//                    } else if (!timerONFlag) {
//                        initFlg = true;
//                        return;
//                    }
                    initFlg = true;
                    return;
                    // CWK2-0108PT2 修正終了
                //v2_2-50変更開始
                //}
                } else if (DATA_ERROR_DIALOG.equals(errCd)) {
                    //画面終了
                    dialogKind = DIALOG_KIND_CLOSE;
                }
                //v2_2-50変更終了

                if (timerONFlag) {
                    showMessageBar(errCd + " " + errMsg);
                }
                if (!initFlg) {
                    setDisplayOn(false);
                    showStatusBar(REFLESH_IN_WATING);
                    // 自動再表示処理を起動します。
                    doRefreshDisplay();
                }
                button6.setEnabled(true);
                timerONFlag = false;
                menuCount = 0;
                return;
            }

            resBO = (SupportInfoResBO) message;
            List resList = resBO.getBasicResultList();
            if (resList != null && resList.size() > 0) {
                resData = (SupportBasicOutputBO) resList.get(0);
                historyList = getTaiouInfoList(resBO.getTaiouRirekiMap(), resData);
            }

            //v2_2-50追加開始
            if (resBO.getTaiouDataList() != null) {
                SupportBasicOutputBO[] taiouDataList = resBO.getTaiouDataList();
                if (taiouDataList[0].getScHikitugiFlg() == SC_SAIHIKITSUGI) {
                    resData.setScHikitugiFlg(taiouDataList[0].getScHikitugiFlg());
                    resData.setScHikitugiFlgNm(taiouDataList[0].getScHikitugiFlgNm());
                }
            }
            //v2_2-50変追加終了
            // タイマー値を取得します。
            if (!timerOKFlag) {
                timerValue = resBO.getTimerVal() * 1000;
                timerOKFlag = true;
            }

            // Local変数の初期化
            menuCount = 0;
            // 初期処理の場合
            if (initFlg) {
                initFlg = false;
                if (paramCP.getTaiouId() == NullValueConstants.LONG_NULL) {
                    this.taiouId = resData.getTaiouId();
                    if (checkTaiouIdUsed(this)) {
                        return;
                    }
                }
            } else {
                // 画面状態を保存します。
                setChkAndBtnStatus();
            }

            // ヘッダ情報を表示します。
            SwingUtilities.invokeLater(new Runnable() {
                public void run() {
                    button1.setEnabled(true);
                    button2.setEnabled(true);
                    // IV-V1-2-3 削除行
                    //button3.setEnabled(true);
                    // IV-V1-2-3 追加行
                    button8.setEnabled(true);
                    button4.setEnabled(true);
                    button5.setEnabled(true);
                    button6.setEnabled(true);
                    // ヘッダデータを表示します。
                    showBasicData();
                    // 詳細データを表示します。
                    showHistoryData();
                    // メニューアイテムの設定
                    setMenuItemsEnableStatus();
                    // 自動再表示処理を起動します。
                    showStatusBar(REFLESH_IN_WATING);
                    showMessageBar(null);
                    // 画面表示中フラグをオフします。
                    setDisplayOn(false);
                    if (timerONFlag) {
                        timerONFlag = false;
                    }
                    doRefreshDisplay();
                }
            });
        }
    }

    //CWK2-0141SP 追加開始
    /**
     * <p>[概要]サーバからのメッセージ受信通知を受けます。</p>
     * <p>[詳細]特にありません。</p>
     * <p>[備考]特にありません。</p>
     * <p>[履 歴] CWK2-0141SP対応により追加。</p>
     * @param message メッセージ。
     */
    public void receiveMessage(ICsMessage[] message) {

        SupportOpcChangeListBO[] resBOs = null;
        // 全国端末の場合
        if (message != null && message.length == 2) {
            if (MHH.isDebug()) {
                MHH.debug("全国OPCレシーブ処理");
            }
            resBOs = new SupportOpcChangeListBO[2];
            if (message[0] == null || message[1] == null) {
                return;
            }
            if (SupportOpcChangeUtil.MESSAGE_ID.equals(message[0].getMessageId())
                    && SupportOpcChangeUtil.MESSAGE_ID.equals(message[1].getMessageId())) {
                resBOs[0] = (SupportOpcChangeListBO) message[0];
                resBOs[1] = (SupportOpcChangeListBO) message[1];
            } else {
                return;
            }
            if (MHH.isDebug()) {
                MHH.debug("１回目のエラーコード：" + resBOs[0].getProcessResult());
                MHH.debug("２回目のエラーコード：" + resBOs[1].getProcessResult());
            }
            if (resBOs[0].isProcessResultError()
                    && resBOs[1].isProcessResultError()) {
                return;
            }

            // 再表示します。
            setDisplayOn(true);
            //スレッドを終了させます。
            if (refreshDisp != null) {
                refreshDisp.cancel();
                refreshDisp = null;
            }
            if (myTimer != null) {
                myTimer.cancel();
                myTimer = null;
            }
            getInitData(false);

        // 片OPCのみの場合
        } else if (message != null && message.length == 1) {
            if (MHH.isDebug()) {
                MHH.debug("片側OPCレシーブ処理");
            }
            resBOs = new SupportOpcChangeListBO[1];

            if (message[0] == null) {
                return;
            }
            if (SupportOpcChangeUtil.MESSAGE_ID.equals(message[0].getMessageId())) {
                resBOs[0] = (SupportOpcChangeListBO) message[0];
            } else {
                return;
            }
            if (MHH.isDebug()) {
                MHH.debug("エラーコード：" + resBOs[0].getProcessResult());
            }
            if (resBOs[0].isProcessResultError()) {
                return;
            }

            // 再表示します。
            setDisplayOn(true);
            //スレッドを終了させます。
            if (refreshDisp != null) {
                refreshDisp.cancel();
                refreshDisp = null;
            }
            if (myTimer != null) {
                myTimer.cancel();
                myTimer = null;
            }
            getInitData(false);
        }
    }
    //CWK2-0141SP 追加終了

    /**
     * <p>[概 要] ステータスバーのの設定を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param statusStr ステータス情報
     */
    private void showStatusBar(String statusStr) {
        label25.setText(statusStr);
    }

    /**
     * <p>[概 要] メッセージバーのの設定を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param msgStr メッセージ内容
     */
    private void showMessageBar(String msgStr) {
        SimpleDateFormat sdf = new SimpleDateFormat("MM'/'dd' 'HH':'mm");
        String refleshTime = sdf.format(new Date());
        if (msgStr == null) {
            label26.setText("画面更新日時：" + refleshTime);
            label26.setForeground(ScreenColorConstants.CHAR_BASE);
        } else {
            String errHeader = "[エラー] ";
            label26.setText(errHeader + msgStr + "(" + refleshTime + ")");
            label26.setForeground(foreErrColor);
        }
    }

    /**
     * <p>[概 要] ステータスバーのの設定を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0108PT2 対応により削除。</p>
     */
//    private void clearDisplayInfo() {
//        button1.setEnabled(false);
//        button2.setEnabled(false);
//        button3.setEnabled(false);
//        button4.setEnabled(false);
//        button5.setEnabled(false);
//        button6.setEnabled(false);
//        resData = null;
//        resBO = null;
//        historyList = null;
//
//        // ヘッダデータを表示します。
//        this.setTitle(FUNCTION_NAME);
//        text1.setText(null);
//        text2.setText(null);
//        text3.setText(null);
//        text3a.setText(null);
//        text4.setText(null);
//        text4.setToolTipText(null);
//        text5.setText(null);
//        text5.setToolTipText(null);
//        text6.setText(null);
//        text7.setText(null);
//        text8.setText(null);
//        text9.setText(null);
//        text10.setText(null);
//        text10a.setVisible(false);
//        text11.setText(null);
//        text12.setText(null);
//        text13.setText(null);
//        text14.setText(null);
//        text15.setText(null);
//        text16.setText(null);
//        text17.setText(null);
//        text18.setText(null);
//        text19.setText(null);
//        text20.setText(null);
//        text21.setText(null);
//        text22.setText(null);
//        text23.setText(null);
//        text24.setText(null);
//
//        // 詳細データを表示します。
//        table1.removeAllData();
//    }

    /**
     * <p>[概 要] 画面ヘッダ情報の設定を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void showBasicData() {

        // 対応番号テキストフィールドです。
        text1.setText(resData.getTaiouNo());

        // 情報種別テキストフィールドです。
        text2.setText(resData.getJohosbtNm());

        // 情報区分テキストフィールドです。
        if (resData.getJohokbnCd() == JohoKbnCdConstants.BL_MONITOR_ON) {
            text3.setText(JohoKbnNmConstants.STR_BL);
            text3a.setText(JohoKbnNmConstants.STR_MONITOR_ON);
        } else if (resData.getJohokbnCd() == JohoKbnCdConstants.BL_MONITOR_OFF) {
            text3.setText(JohoKbnNmConstants.STR_BL);
            text3a.setText(JohoKbnNmConstants.STR_MONITOR_OFF);
        } else if (resData.getJohokbnCd() == JohoKbnCdConstants.EXBIZ_MONITOR_ON) {
            text3.setText(JohoKbnNmConstants.STR_EXBIZ);
            text3a.setText(JohoKbnNmConstants.STR_MONITOR_ON);
        } else if (resData.getJohokbnCd() == JohoKbnCdConstants.EXBIZ_MONITOR_OFF) {
            text3.setText(JohoKbnNmConstants.STR_EXBIZ);
            text3a.setText(JohoKbnNmConstants.STR_MONITOR_OFF);
        } else {
            text3.setText(null);
            text3a.setText(null);
        }

        // ＦＤＣテキストフィールドです。
        text4.setText(resData.getTcardUmFlgNm());
        List list = getTaiouInfoList(resBO.getKosyoMap(), resData);
        if (list != null && list.size() > 0) {
            StringBuffer txtBuf = new StringBuffer(ClientUtil.TOOL_TIP_HEAD_TEXT);
            for (int i = 0; i < list.size(); i++) {
                if (i > 0) {
                    txtBuf.append("<p>");
                }
                txtBuf.append(((SupportFdcCardBO) list.get(i)).getCardNo());
            }
            txtBuf.append(ClientUtil.TOOL_TIP_FOOT_TEXT);
            text4.setToolTipText(txtBuf.toString());
        } else {
            text4.setToolTipText(null);
        }

        // メーカ公開テキストフィールドです。
        text5.setText(resData.getJohosbtFlgNm());
        list = getTaiouInfoList(resBO.getMakerKoukaiMap(), resData);
        if (list != null && list.size() > 0) {
            StringBuffer txtBuf = new StringBuffer(ClientUtil.TOOL_TIP_HEAD_TEXT);
            for (int i = 0; i < list.size(); i++) {
                if (i > 0) {
                    txtBuf.append("<p>");
                }
                txtBuf.append(((SupportMakerOpenBO) list.get(i)).getMakerNm());
            }
            txtBuf.append(ClientUtil.TOOL_TIP_FOOT_TEXT);
            text5.setToolTipText(txtBuf.toString());
        } else {
            text5.setToolTipText(null);
        }

        // ＥＮＧ設置
        text6.setText(resData.getEngineFlgNm());

        // エリアテキストフィールドです。
        text7.setText(resData.getSitenNm());

        // 県域テキストフィールドです。
        text8.setText(resData.getEigyoNm());

        // サービスセンタテキストフィールドです。
        text9.setText(resData.getScNm());

        // 特定作業ラベルです。
        text10a.setVisible((resData.getTokuteiFlg() == TokuteiOnFlgConstants.FLAG_ON));

        // ビル
        text10.setText(StringUtil.ltrim(resData.getBlrankNm() + resData.getBillTaNm()));

        // フロア
        text11.setText(resData.getFloorTaNm());

        // 設備・号器
        text12.setText("");
        // CWK2-0148 FC 修正開始
//        String setubi = ((resData.getTaiouSotNm() == null) ? "" : resData.getTaiouSotNm())
//                + " "
//                + ((resData.getSotNm2() == null) ? "" : resData.getSotNm2());
        String setubi = SComFomatter.padding(resData.getTaiouSotNm(), 80, " ", true);
        if (resData.getTaiouSotNm() != null && resData.getSotNm2() != null && !resData.getSotNm2().equals("")) {
            setubi = SComFomatter.padding(
                    resData.getTaiouSotNm() + " " + resData.getSotNm2(), 80, " ", true);
        }
        // CWK2-0148 FC 修正終了

        //CWK2-0030PT3 修正開始
        //if (setubi.length() > 1) {
        //    text12.setText(SComFomatter.padding(setubi, 80, " ", true) + " "
        //            + SComFomatter.padding(resData.getGoki(), 4, " ", false));
        //}
        if (resData.getGoki() != NullValueConstants.INT_NULL) {
            text12.setText(setubi + " "
                    + SComFomatter.padding(resData.getGoki(), 4, " ", false));
        } else {
            text12.setText(setubi + " "
                    + SComFomatter.padding("-", 4, " ", false));
        }
        //CWK2-0030PT3 修正終了

        //v2_2-50追加行
        text27.setText(resData.getScHikitugiFlgNm());
        //v2_2-32追加行
        text28.setText(resData.getOpcHyoujiNm());

        // 画面タイトルの設定
        String addTitle = FUNCTION_NAME;
        if (resData.getBillTaNm() != null) {
            addTitle = addTitle + "　" + resData.getBillTaNm().trim();
        }

        // 停電の場合、タイトルにビル以外を表示しない。
        if (resData.getKeihousbtCd() != KeihouSbtCdConstants.POWER_FAILURE) {
            String taiouSotNm = (resData.getTaiouSotNm() == null) ? "" : resData.getTaiouSotNm().trim();
            String sotNm2 = (resData.getSotNm2() == null) ? "" : resData.getSotNm2().trim();
            if (taiouSotNm.length() > 0) {
                taiouSotNm = (sotNm2.length() > 0) ? (taiouSotNm + " " + sotNm2) : taiouSotNm;
            } else {
                taiouSotNm = (sotNm2.length() > 0) ? sotNm2 : "";
            }
            // 号器
            if (taiouSotNm.length() > 0 && resData.getGoki() != NullValueConstants.INT_NULL) {
                taiouSotNm = taiouSotNm + " " + String.valueOf(resData.getGoki());
            } else if (resData.getGoki() != NullValueConstants.INT_NULL) {
                taiouSotNm = String.valueOf(resData.getGoki());
            }
            addTitle = addTitle + "　" + taiouSotNm;
        }
        this.setTitle(addTitle);

        // 発生日時テキストフィールドです。
        String hatuDt = convTimeStamp(resData.getHatuDt());
        //v2_2-15変更開始
        //if ((hatuDt.length() == 16)
        //        && (resData.getKeihodtHaSbt() == KeihoDtSbtFlgConstants.INIT_INFO)) {
        //    hatuDt = "(" + hatuDt.substring(0, 10) + ") ("
        //            + hatuDt.substring(11) + ")";
        //}
        if ((hatuDt.length() == 19)
                && (resData.getKeihodtHaSbt() == KeihoDtSbtFlgConstants.INIT_INFO)) {
            hatuDt = "(" + hatuDt + ")";
        }
        //v2_2-15変更終了
        text13.setText(hatuDt);

        // 継続中の場合、赤色表示
        //CWK2-0103MA 修正開始
        //if (resData.getKeizokuFlg() == KeizokuFlgConstants.ON) {
        //    text13.setForeground(foreAlarmIn);
        //} else {
        //    text13.setForeground(defaultForeColor);
        //}
        text13.setForeground(defaultForeColor);
        //CWK2-0103MA 修正終了

        // 復旧日時テキストフィールドです。
        String hukuDt = convTimeStamp(resData.getHukuDt());
        //v2_2-15変更開始
        //if ((hukuDt.length() == 16)
        //        && (resData.getKeihodtFuSbt() == KeihoDtSbtFlgConstants.INIT_INFO)) {
        //    hukuDt = "(" + hukuDt.substring(0, 10) + ") ("
        //            + hukuDt.substring(11) + ")";
        //}
        if ((hukuDt.length() == 19)
                && (resData.getKeihodtFuSbt() == KeihoDtSbtFlgConstants.INIT_INFO)) {
            hukuDt = "(" + hukuDt + ")";
        }
        //v2_2-15変更終了
        text14.setText(hukuDt);

        // 警報種別テキストフィールドです。
        StringBuffer ksbNm = new StringBuffer();
        if (resData.getKeihousbtNm() != null) {
            ksbNm.append(resData.getKeihousbtNm());
        } else {
            ksbNm.append("");
        }
        if (resData.getKyoyuFlgNm() != null) {
            ksbNm.append(resData.getKyoyuFlgNm());
        }
        text15.setText(ksbNm.toString());

        // 警報内容テキストフィールドです。
        text16.setText(resData.getKeihouTaNm());

        // 対応分類テキストフィールドです。
        text17.setText(resData.getTaioubunruiNm());

        // 警報種別ＣＤにより判定します。
        int keihousbtCd = resData.getKeihousbtCd();
        Color foreColor = defaultForeColor;
        Color backColor = defaultBackColor;

        if (keihousbtCd == KeihouSbtCdConstants.SMJ) {
            foreColor = ScreenColorConstants.CHAR_SMJ;
            backColor = ScreenColorConstants.BACK_SMJ;
        } else if (keihousbtCd == KeihouSbtCdConstants.MJ) {
            foreColor = ScreenColorConstants.CHAR_MJ;
            backColor = ScreenColorConstants.BACK_MJ;
        } else if (keihousbtCd == KeihouSbtCdConstants.COMM_TROUBLE) {
            foreColor = ScreenColorConstants.CHAR_COMM_TRBL;
            backColor = ScreenColorConstants.BACK_COMM_TRBL;
        } else if (keihousbtCd == KeihouSbtCdConstants.POWER_FAILURE) {
            foreColor = ScreenColorConstants.CHAR_POWERFAIL;
            backColor = ScreenColorConstants.BACK_POWERFAIL;
        } else if (keihousbtCd == KeihouSbtCdConstants.MN) {
            foreColor = ScreenColorConstants.CHAR_MN;
            backColor = ScreenColorConstants.BACK_MN;
        } else if (keihousbtCd == KeihouSbtCdConstants.ST) {
            foreColor = ScreenColorConstants.CHAR_ST;
            backColor = ScreenColorConstants.BACK_ST;
        } else if (keihousbtCd == KeihouSbtCdConstants.US) {
            foreColor = ScreenColorConstants.CHAR_US;
            backColor = ScreenColorConstants.BACK_US;
        } else if (keihousbtCd != NullValueConstants.INT_NULL) {
            foreColor = ScreenColorConstants.CHAR_OTHER;
            backColor = ScreenColorConstants.BACK_OTHER;
        }

        text15.setForeground(foreColor);
        text15.setBackground(backColor);

        text16.setForeground(foreColor);
        text16.setBackground(backColor);

        text17.setForeground(foreColor);
        text17.setBackground(backColor);

        // ０報連絡状況
        int cd = resData.getZerohouCd();
        String text = CHAR_OF_INIT_STATUS;
        if (cd == ZerohouCdConstants.EXECUTING) {
            text18.getTextArea().setBackground(backSupportDoing);
            if (resData.getZerohouE() >= resData.getZerohouSu()) {
                text = " " + resData.getZerohouSu() + "/" + resData.getZerohouSu()
                        + "\n 完了";
            } else {
                text = " " + resData.getZerohouE() + "/" + resData.getZerohouSu()
                        + "\n 完了";
            }
        } else if (cd == ZerohouCdConstants.FIN) {
            text18.getTextArea().setBackground(backSupportDone);
            if (resData.getZerohouE() >= resData.getZerohouSu()) {
                text = " " + resData.getZerohouSu() + "/" + resData.getZerohouSu()
                        + "\n 完了";
            } else {
                text = " " + resData.getZerohouE() + "/" + resData.getZerohouSu()
                        + "\n 完了";
            }
        } else {
            text18.getTextArea().setBackground(renrakuBackColor);
        }
        text18.setText(text);

        // 電力会社連絡状況
        cd = resData.getRenDenCd();
        text = CHAR_OF_INIT_STATUS;
        if (cd == RenDenCdConstants.FIN) {
            text19.getTextArea().setBackground(backSupportDone);
            text = "\n 完了";
        } else {
            text19.getTextArea().setBackground(renrakuBackColor);

        }
        text19.setText(text);

        // 駆付け要請
        cd = resData.getKaketukeReCd();
        text = CHAR_OF_INIT_STATUS;
        if (cd == KaketukeReCdConstants.FIN) {
            text20.getTextArea().setBackground(backSupportDone);
            text = "\n 完了";
        } else {
            text20.getTextArea().setBackground(renrakuBackColor);

        }
        text20.setText(text);

        // 駆付け
        cd = resData.getKaketukeCd();
        text = CHAR_OF_INIT_STATUS;
        if (cd == KaketukeCdConstants.EXECUTING) {
            text21.getTextArea().setBackground(backSupportDoing);
            text = "\n  中";
        } else if (cd == KaketukeCdConstants.FIN) {
            text21.getTextArea().setBackground(backSupportDone);
            text = "\n 完了";
        } else {
            text21.getTextArea().setBackground(renrakuBackColor);

        }
        text21.setText(text);

        // 修理措置
        cd = resData.getSyuuriCd();
        text = CHAR_OF_INIT_STATUS;
        if (cd == SyuuriCdConstants.EXECUTING) {
            text22.getTextArea().setBackground(backSupportDoing);
            text = "\n  中";
        } else if (cd == SyuuriCdConstants.SUB_RECOVERY) {
            text22.getTextArea().setBackground(backSupportDoing);
            text = "\n仮回復";
        } else if (cd == SyuuriCdConstants.RECOVERY) {
            text22.getTextArea().setBackground(backSupportDone);
            text = "\n本回復";
        } else {
            text22.getTextArea().setBackground(renrakuBackColor);

        }
        text22.setText(text);

        // 終報連絡
        cd = resData.getRenEndCd();
        text = CHAR_OF_INIT_STATUS;
        if (cd == RenEndCdConstants.EXECUTING) {
            text23.getTextArea().setBackground(backSupportDoing);
            if (resData.getRenEndE() >= resData.getZerohouSu()) {
                text = " " + resData.getZerohouSu() + "/" + resData.getZerohouSu()
                        + "\n 完了";
            } else {
                text = " " + resData.getRenEndE() + "/" + resData.getZerohouSu()
                        + "\n 完了";
            }
        } else if (cd == RenEndCdConstants.FIN) {
            text23.getTextArea().setBackground(backSupportDone);
            if (resData.getRenEndE() >= resData.getZerohouSu()) {
                text = " " + resData.getZerohouSu() + "/" + resData.getZerohouSu()
                        + "\n 完了";
            } else {
                text = " " + resData.getRenEndE() + "/" + resData.getZerohouSu()
                        + "\n 完了";
            }
        } else {
            text23.getTextArea().setBackground(renrakuBackColor);

        }
        text23.setText(text);

        // 最終検査
        cd = resData.getEknsaCd();
        text = CHAR_OF_INIT_STATUS;
        if (cd == EKnsaConstants.FIN) {
            text24.getTextArea().setBackground(backSupportDone);
            text = "\n 完了";
        } else {
            text24.getTextArea().setBackground(renrakuBackColor);

        }
        text24.setText(text);
    }

    /**
     * <p>[概要]表示情報をテーブルデータに加工します。</p>
     * <p>[詳細]特にありません。</p>
     * <p>[備考]特にありません。</p>
     * @param historyBO 履歴詳細データ
     * @param styleType スタイルタイプ
     * @return 詳細データ行
     */
    private BaseTableRowGroup getGroupRows(SupportHistoryOutputBO historyBO,
            int styleType) {

        if (historyBO == null) {
            return null;
        }

        // 対応内容で総行数を決定します。
        int rowGropuSize = 4;
        String taiouNaiyo = historyBO.getTaiouNaiyo();
        String[] naiyo = new String[0];
        if (taiouNaiyo != null) {
            String[] temp = taiouNaiyo.split("\n");
            List naiyoList = new ArrayList();
            for (int i = 0; i < temp.length; i++) {
                String[] temp2 = StringSplitter.split(temp[i], 40);
                for (int j = 0; j < temp2.length; j++) {
                    naiyoList.add(temp2[j]);
                }
            }
            naiyo = (String[]) naiyoList.toArray(new String[0]);
        }
        int lenNaiyo = (naiyo == null) ? 0 : naiyo.length;
        rowGropuSize = (lenNaiyo > rowGropuSize) ? lenNaiyo : rowGropuSize;

        // 詳細行を生成します。
        BaseTableRowGroup columnData = new BaseTableRowGroup(TABLE_COLUMN_SIZE,
                rowGropuSize,
                INCREMENT_GAP);
        BaseTableRow tablerow1 = new BaseTableRow(TABLE_COLUMN_SIZE);
        BaseTableRow tablerow2 = new BaseTableRow(TABLE_COLUMN_SIZE);
        BaseTableRow tablerow3 = new BaseTableRow(TABLE_COLUMN_SIZE);
        BaseTableRow tablerow4 = new BaseTableRow(TABLE_COLUMN_SIZE);

        tablerow1.setHeight(ROW_HEIGHT);
        tablerow2.setHeight(ROW_HEIGHT);
        tablerow3.setHeight(ROW_HEIGHT);
        tablerow4.setHeight(ROW_HEIGHT);

        // 選択チェックボックス
        //チェックボックスを作成
        final BaseCheckBox checkBox = new BaseCheckBox();
        ActionDispatcher eventDispatcher = new ActionDispatcher(checkBox);
        long taiouRid = historyBO.getTaiouRid();
        checkBoxList.add(checkBox);
        taiouRidList.add(new Long(taiouRid));

        // チェックボックスを非選択状態に設定
        if (chkBoxStatusSet != null && chkBoxStatusSet.contains(new Long(taiouRid))) {
            checkBox.setSelected(true);
            checkCount++;
        } else {
            checkBox.setSelected(false);
        }
        // チェックボックスを透明化に設定
        checkBox.setOpaque(false);

        // サイズを設定
        checkBox.setSize(20, 15);

        // チェックボックスにアクションを追加
        checkBox.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                //チェック有無判断
                if (checkBox.isSelected()) {
                    //選択の場合
                    checkCount++;
                    setMenuItemsEnableStatus();
                } else {
                    //非選択の場合
                    checkCount--;
                    setMenuItemsEnableStatus();
                }
            }
        });
        // パネルをアイテムに設置
        tablerow1.setValueAt(checkBox, 0);
        //CWK2-0010PT2 修正開始
//        tablerow2.setValueAt("  ", 0);
//        tablerow3.setValueAt("  ", 0);
//        tablerow4.setValueAt("  ", 0);
        tablerow2.setValueAt(eventDispatcher, 0);
        tablerow3.setValueAt(eventDispatcher, 0);
        tablerow4.setValueAt(eventDispatcher, 0);
        //CWK2-0010PT2 修正終了

        // 対応日時
        String dt1 = convTimeStamp(historyBO.getTaiouMdt());
        //v2_2-15変更行
        //if (dt1 != null && dt1.length() == 16) {
        if (dt1 != null && dt1.length() == 19) {
            if (historyBO.getKeihodtSbt() == KeihoDtSbtFlgConstants.INIT_INFO) {
                tablerow1.setValueAt("(" + dt1.substring(0, 10) + ")", 1);
                tablerow2.setValueAt("(" + dt1.substring(11) + ")", 1);
            } else {
                tablerow1.setValueAt(dt1.substring(0, 10), 1);
                tablerow2.setValueAt(dt1.substring(11), 1);
            }
        }

        // 対応区分
        tablerow1.setValueAt(historyBO.getTaiouKbnNm(), 2);

        // エリア,県域,サービスセンタ
        tablerow1.setValueAt(historyBO.getSitenNm(), 3);
        tablerow2.setValueAt(historyBO.getEigyoNm(), 3);
        tablerow3.setValueAt(historyBO.getScNm(), 3);

        // ビル
        tablerow4.setValueAt(StringUtil.ltrim(historyBO.getBlrankNm() + historyBO.getBillTaNm()), 3);

        // ツールチップ
        String billKnm = historyBO.getBillKnm();
        String billSnkai = historyBO.getSisnkaiBkNm();
        String tipText = "";
        if (billKnm != null && billKnm.length() > 0) {
            tipText = "ビル読み仮名　　：" + billKnm;
        }
        if (tipText.length() > 0 && billSnkai != null && billSnkai.length() > 0) {
            tipText = tipText + "<p>" + "ビル資産管理会社：" + billSnkai;
        }
        if (tipText.length() > 0) {
        // IV-V1-2-1 変更行
            //columnData.addToolTipText(new JCCellRange(0, 3, rowGropuSize - 1, 3),
            columnData.addToolTipText(new BaseTableCellRange(0, 3, rowGropuSize - 1, 3),
                    ClientUtil.TOOL_TIP_HEAD_TEXT + tipText + ClientUtil.TOOL_TIP_FOOT_TEXT);
        } else {
        // IV-V1-2-1 変更行
            //columnData.addToolTipText(new JCCellRange(0, 3, rowGropuSize - 1, 3), null);
            columnData.addToolTipText(new BaseTableCellRange(0, 3, rowGropuSize - 1, 3), null);
        }

        // フロア
        tablerow1.setValueAt(historyBO.getFloorTaNm(), 4);

        // 設備・号器
        String strTaiouSotNm = historyBO.getTaiouSotNm();
        // 対応装置名称が指定バイト数を超えていた場合、分割します。
        String[] splitTaiouSoti = StringSplitter.split(strTaiouSotNm, 40);
        if (splitTaiouSoti != null && splitTaiouSoti.length > 0) {
            tablerow2.setValueAt(splitTaiouSoti[0], 4);
        }
        if (splitTaiouSoti != null && splitTaiouSoti.length > 1) {
            tablerow3.setValueAt(splitTaiouSoti[1], 4);
        } else {
            tablerow3.setValueAt(historyBO.getSotNm2(), 4);
        }

        // ユニット台数のツールチップ
        tipText = "ユニット台数："
                + SComFomatter.padding(historyBO.getUnitSu(), 4, " ", true);
        if (historyBO.getUnitSu() != NullValueConstants.INT_NULL) {
        // IV-V1-2-1 変更行
            //columnData.addToolTipText(new JCCellRange(0, 4, rowGropuSize - 1, 4),
            columnData.addToolTipText(new BaseTableCellRange(0, 4, rowGropuSize - 1, 4),
                    ClientUtil.TOOL_TIP_HEAD_TEXT + tipText + ClientUtil.TOOL_TIP_FOOT_TEXT);
        } else {
        // IV-V1-2-1 変更行
            //columnData.addToolTipText(new JCCellRange(0, 4, rowGropuSize - 1, 4), null);
            columnData.addToolTipText(new BaseTableCellRange(0, 4, rowGropuSize - 1, 4), null);
        }
        if (historyBO.getGoki() != NullValueConstants.INT_NULL) {
            tablerow4.setValueAt("" + historyBO.getGoki(), 4);
        } else {
            tablerow4.setValueAt("－", 4);
        }

        // 資産管理会社、資産管理事業所
        String sisanComp = historyBO.getSisnkaiTaNm();
        if (sisanComp != null) {
            String[] xResult = StringSplitter.split(sisanComp, 40);
            tablerow1.setValueAt(xResult[0], 5);
            if (xResult.length > 1) {
                tablerow2.setValueAt(xResult[1], 5);
            }
        } else {
            tablerow1.setValueAt("", 5);
        }
        String sisanJimusyo = historyBO.getSisnjgshNm();
        if (sisanJimusyo != null) {
            String[] xResult = StringSplitter.split(sisanJimusyo, 40);
            tablerow3.setValueAt(xResult[0], 5);
            if (xResult.length > 1) {
                tablerow4.setValueAt(xResult[1], 5);
            }
        } else {
            tablerow3.setValueAt("", 5);
        }

        // 警報種別
        int keihousbtCd = historyBO.getKeihousbtCd();
        Color foreColor = null;
        Color backColor = null;

        // 警報種別ＣＤにより判定します。
        if (keihousbtCd == KeihouSbtCdConstants.SMJ) {
            foreColor = ScreenColorConstants.CHAR_SMJ;
            backColor = ScreenColorConstants.BACK_SMJ;
        } else if (keihousbtCd == KeihouSbtCdConstants.MJ) {
            foreColor = ScreenColorConstants.CHAR_MJ;
            backColor = ScreenColorConstants.BACK_MJ;
        } else if (keihousbtCd == KeihouSbtCdConstants.COMM_TROUBLE) {
            foreColor = ScreenColorConstants.CHAR_COMM_TRBL;
            backColor = ScreenColorConstants.BACK_COMM_TRBL;
        } else if (keihousbtCd == KeihouSbtCdConstants.POWER_FAILURE) {
            foreColor = ScreenColorConstants.CHAR_POWERFAIL;
            backColor = ScreenColorConstants.BACK_POWERFAIL;
        } else if (keihousbtCd == KeihouSbtCdConstants.MN) {
            foreColor = ScreenColorConstants.CHAR_MN;
            backColor = ScreenColorConstants.BACK_MN;
        } else if (keihousbtCd == KeihouSbtCdConstants.ST) {
            foreColor = ScreenColorConstants.CHAR_ST;
            backColor = ScreenColorConstants.BACK_ST;
        } else if (keihousbtCd == KeihouSbtCdConstants.US) {
            foreColor = ScreenColorConstants.CHAR_US;
            backColor = ScreenColorConstants.BACK_US;
        } else if (keihousbtCd != NullValueConstants.INT_NULL) {
            foreColor = ScreenColorConstants.CHAR_OTHER;
            backColor = ScreenColorConstants.BACK_OTHER;
        }

        // 警報種別
        StringBuffer ksbNm = new StringBuffer();
        if (historyBO.getKeihousbtNm() != null) {
            ksbNm.append(historyBO.getKeihousbtNm());
        } else {
            ksbNm.append("");
        }
        if (historyBO.getKyoyuFlgNm() != null) {
            ksbNm.append(historyBO.getKyoyuFlgNm());
        }
        tablerow1.setValueAt(ksbNm.toString(), 6);

        // 警報内容
        tablerow2.setValueAt(historyBO.getKeihouTaNm(), 6);

        // 発生／復旧
        String heHuflg = "";
        int intflg = historyBO.getHeHuFlg();
        if (intflg == HeHuFlgConstants.RESTORATION) {
            heHuflg = "復旧";
        } else if (intflg == HeHuFlgConstants.GENERATING) {
            heHuflg = "発生";
        }

        tablerow3.setValueAt(heHuflg, 6);

        // 対応分類
        tablerow4.setValueAt(historyBO.getTaioubunruiNm(), 6);

        // 計測情報
        long keisokuId = historyBO.getKeisokuGid();
        if (keisokuId != NullValueConstants.LONG_NULL) {
            tablerow1.setValueAt("●", 7);
        }

        // 診断情報
        String shindan = historyBO.getShindanG();
        if (shindan != null && shindan.length() > 0) {
            tablerow1.setValueAt("●", 8);
        }

        // ＲＥ試験
        String resiken = "";
        int resikenFlg = historyBO.getResikenFlg();
        if (resikenFlg == ReSikenFlgConstants.FLAG_ON) {
            resiken = "●";
        }
        tablerow1.setValueAt(resiken, 9);

        // 設備試験
        String stsiken = "";
        int sikenFlg = historyBO.getSikenFlg();
        if (sikenFlg == SikenFlgConstants.FLAG_ON) {
            stsiken = "●";
        }
        tablerow1.setValueAt(stsiken, 10);

        // 遠隔試験
        String ensiken = "";
        int ensikenFlg = historyBO.getEnsikenFlg();
        if (ensikenFlg == EnsikenFlgConstants.FLG_TEST) {
            ensiken = "●";
        }
        tablerow1.setValueAt(ensiken, 11);

        // 設備新設
        String sinsetu = "";
        int sinsetuFlg = historyBO.getSinsetuFlg();
        if (sinsetuFlg == SinsetuFlgConstants.FLAG_ON) {
            sinsetu = "●";
        }
        tablerow1.setValueAt(sinsetu, 12);

        // 対応先
        tablerow1.setValueAt(historyBO.getAudiCompNm(), 13);
        tablerow2.setValueAt(historyBO.getAudiBumnNm(), 13);
        tablerow3.setValueAt(historyBO.getAudiTaioTaNm(), 13);
        tablerow4.setValueAt(historyBO.getAudiTel(), 13);

        // 連絡方向
        String renrakuDom = "";
        int renrakuDomFlg = historyBO.getRenrakuDom();
        if (renrakuDomFlg == RenrakuDomConstants.LEFT) {
            renrakuDom = "←";
        } else if (renrakuDomFlg == RenrakuDomConstants.RIGHT) {
            renrakuDom = "→";
        }
        tablerow1.setValueAt(renrakuDom, 14);

        // 対応者
        // 対応者（会社名）
        tablerow1.setValueAt(historyBO.getJisya(), 15);
        // 対応者（部署名）
        tablerow2.setValueAt(historyBO.getJibmn(), 15);
        // 対応者（担当者）
        tablerow3.setValueAt(historyBO.getTaiouNm(), 15);

        // 対応内容
        if (lenNaiyo > 0) {
            tablerow1.setValueAt(naiyo[0], 16);
        }
        if (lenNaiyo > 1) {
            tablerow2.setValueAt(naiyo[1], 16);
        }
        if (lenNaiyo > 2) {
            tablerow3.setValueAt(naiyo[2], 16);
        }
        if (lenNaiyo > 3) {
            tablerow4.setValueAt(naiyo[3], 16);
        }

        // ▼ボタン
        boolean hiddenFlg = false;
        if (rowGropuSize > 4) {
            // IV-V1-2-1 変更開始
            String buttonText = NARROW_DOWN_TEXT;
            if (hiddenBtnStatusSet != null && hiddenBtnStatusSet.contains(new Long(taiouRid))) {
                buttonText = OPEN_UP_TEXT;
                hiddenFlg = true;
            }

            //全詳細行非表示ボタンを生成
            BaseButton buttonAllHidden = new BaseButton(buttonText);
            buttonAllHidden.setBorder(BorderFactory.createEmptyBorder());
            buttonAllHidden.setOpaque(false);
            //全詳細行非表示ボタンのアクションを追加
            //ボタンのアクションを追加
            buttonAllHidden.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent event) {

                  //表示状態フラグを反転して取得
                  boolean hidden = !group.getTableRow(pointInt).isHidden();

                  int rowCount = group.getGroupRowCount();

                  BaseButton buttonRow = null;

                  int j = 0;
                  while (intJ[j] != 0) {
                      //行からボタンを取得する
                      IBaseTableRow row = group.getTableRow(0);
                      if (panelFlg) {
                          TableCellPanel panel = (TableCellPanel)row.getValueAt(intJ[j]);
                          if (panel != null && 1 == panel.getComponentCount()) {
                              buttonRow = (BaseButton)panel.getComponent(0);
                          }
                      } else {
                          // パネルがない場合、直接取り出します。
                          buttonRow = (BaseButton)row.getValueAt(intJ[j]);
                      }

                      //明細行があるとき
                      if (pointInt <= rowCount) {

                          if (!hidden) {
                              //明細行が表示状態である場合
                              button.setText(NARROW_DOWN_TEXT);
                              if (buttonRow != null) {
                                  buttonRow.setText(NARROW_DOWN_TEXT);
                              }
                          } else {
                              button.setText(OPEN_UP_TEXT);
                              if (buttonRow != null) {
                                  buttonRow.setText(OPEN_UP_TEXT);
                              }
                          }

                          //BaseTableDataView view = (BaseTableDataView) table.getDataView();
                          //int viewRowIndex = view.getDataRowIndex(group);
                          int viewRowIndex = 0;

                          if (0 <= viewRowIndex) {

                              for (int i = pointInt; i < rowCount; i++) {
                                  int index = viewRowIndex + i;
                                  IBaseTableRow tablerow = group.getTableRow(i);
                                  tablerow.setHidden(hidden);
                                  table.setRowHidden(index, tablerow.isHidden(), group, tablerow);
                              }
                          }
                      }
                      j++;
                  }
              }
            });
            // IV-V1-2-1 変更終了
            
            //全詳細行非表示ボタンのサイズを設定
            buttonAllHidden.setSize(26, 20);
            //パネルをアイテムに設置
            tablerow1.setValueAt(buttonAllHidden, 17);
            hiddenButtonMap.put(new Long(taiouRid), buttonAllHidden);
        }

        // 連絡手段、連絡結果
        tablerow1.setValueAt(historyBO.getRenrakusNm(), 18);
        tablerow2.setValueAt(historyBO.getRenrakuKekaNm(), 18);
        int kekaCd = historyBO.getRenrakuKeka();
        if (kekaCd == RenrakuKekaConstants.ERROR) {
            tablerow3.setValueAt(historyBO.getNgYouin(), 18);
        }

        // メール受領確認日時
        String dt2 = convTimeStamp(historyBO.getAudiJryoDt());
        if (dt2 != null && dt2.length() > 0) {
            tablerow1.setValueAt(dt2.substring(0, 10), 19);
            tablerow2.setValueAt(dt2.substring(11), 19);
        }

        // 関連ファイル
        int fillcnt = historyBO.getRelatedFileCnt();
        if (fillcnt > 0) {
            tablerow1.setValueAt("●", 20);
        }

        // 警報マスク
        int keihouflg = historyBO.getKeihoMskFlg();
        if (keihouflg == KeihoMskFlgConstants.OUT) {
            tablerow1.setValueAt("対象外", 21);
        } else if (keihouflg == KeihoMskFlgConstants.TARGET) {
            tablerow1.setValueAt("対象", 21);
        } else if (keihouflg == KeihoMskFlgConstants.SUSPEND) {
            tablerow1.setValueAt("中断", 21);
        }

        // 警報マスク中
        int keihoucflg = historyBO.getKeihoMskcFlg();
        if (keihoucflg == KeihoMskcFlgConstants.MASK) {
            tablerow3.setValueAt("マスク中", 21);
        }

        // 停電マスク
        int teidenflg = historyBO.getTidenmskFlg();
        if (teidenflg == TidenMskFlgConstants.FLG_NOT_TARGET) {
            tablerow1.setValueAt("対象外", 22);
        } else if (teidenflg == TidenMskFlgConstants.FLG_TARGET) {
            tablerow1.setValueAt("対象", 22);
        } else if (teidenflg == TidenMskFlgConstants.FLG_RELEASE) {
            tablerow1.setValueAt("解除", 22);
        }

        // 停電マスク中
        int teidencflg = historyBO.getTidenmskcFlg();
        if (teidencflg == TidenMskcFlgConstants.FLG_MASK
                || teidencflg == TidenMskcFlgConstants.BEFORE_JUDGE) {
            tablerow3.setValueAt("マスク中", 22);
        }

        // 放電中マスク
        int houdencflg = historyBO.getHoudenFlg();
        if (houdencflg == HoudenFlgConstants.MASK) {
            tablerow1.setValueAt("マスク中", 23);
        }

        // 通信異常マスク
        int tushincflg = historyBO.getTushincFlg();
        if (tushincflg == TushinCFlgConstants.MASK) {
            tablerow1.setValueAt("マスク中", 24);
        }

        // B系マスク
        int bkeicflg = historyBO.getBkeiFlg();
        if (bkeicflg == BkeiFlgConstants.FLG_MASK) {
            tablerow1.setValueAt("マスク中", 25);
        }

        for (int j = 0; j < TABLE_COLUMN_SIZE; j++) {
            //セルスタイルを作成し以下設定する。
            BaseCellStyle cellStyle = new BaseCellStyle();
            BaseCellStyle cellStyle1 = new BaseCellStyle();

            //カラムのボーダー設定変数
            // IV-V1-2-1 削除開始
            //int cellBorderSide = 0;
            //int cellBorderSide1 = 0;
            // IV-V1-2-1 削除終了
            // IV-V1-2-1 追加開始
            MyBevelBorder cellBorder = null;
            MyBevelBorder cellBorder1 = null;
            // IV-V1-2-1 追加終了

            if (j != 16) {
                // IV-V1-2-1 変更行
                //cellBorderSide = cellBorderSide | JCTableEnum.BORDERSIDE_RIGHT;
                cellBorder = new MyBevelBorder(BevelBorder.RAISED, false, true, false, true);
            }
            if (j != 17) {
                // IV-V1-2-1 変更行
                //cellBorderSide = cellBorderSide | JCTableEnum.BORDERSIDE_LEFT;
                cellBorder = new MyBevelBorder(BevelBorder.RAISED, false, true, false, true);
            }

            if (styleType != 1) {
                // IV-V1-2-1 変更行
                //cellBorderSide1 = cellBorderSide | JCTableEnum.BORDERSIDE_TOP;
                cellBorder1 = new MyBevelBorder(BevelBorder.RAISED, true, true, false, true);
            } else {
                // IV-V1-2-1 変更行
                //cellBorderSide1 = cellBorderSide;
                cellBorder1 = new MyBevelBorder(BevelBorder.RAISED, false, true, false, true);
            }
            // IV-V1-2-1 変更開始
            //cellStyle.setCellBorderSides(cellBorderSide);
            cellStyle.setBorder(cellBorder);
            //cellStyle1.setCellBorderSides(cellBorderSide1);
            cellStyle1.setBorder(cellBorder1);
            // IV-V1-2-1 変更終了

            //セルの編集可不可設定
            //チェックボックス以外の場合はセルの編集を不可にする
            cellStyle.setEditable(false);
            cellStyle1.setEditable(false);

            //垂直位置を中央に設定
            cellStyle.setVerticalAlignment(BaseLabel.CENTER);
            cellStyle1.setVerticalAlignment(BaseLabel.CENTER);

            //水平位置の指定
            if (j == 0 || (j >= 7 && j <= 12) || j >= 20 || j == 14) {
                //選択、関連済み、作成完了の場合、水平位置を中央揃え
                cellStyle.setHorizontalAlignment(BaseLabel.CENTER);
                cellStyle1.setHorizontalAlignment(BaseLabel.CENTER);
            } else {
                //その他は左揃え
                cellStyle.setHorizontalAlignment(BaseLabel.LEFT);
                cellStyle1.setHorizontalAlignment(BaseLabel.LEFT);
            }

            if (j == 6 && backColor != null && foreColor != null) {
                //背景色
                cellStyle.setBackground(backColor);
                cellStyle1.setBackground(backColor);
                //前景色
                cellStyle.setForeground(foreColor);
                cellStyle1.setForeground(foreColor);
            }

            //スタイルをセット
            tablerow1.setCellStyleAt(cellStyle1, j);
            tablerow3.setCellStyleAt(cellStyle, j);
            if (rowGropuSize == 4) {
                BaseCellStyle cellStyle4 = new BaseCellStyle();
                // IV-V1-2-1 変更開始
                //int cellSides4 = cellStyle.getCellBorderSides();
                //cellSides4 = cellSides4 | JCTableEnum.BORDERSIDE_BOTTOM;
                MyBevelBorder cellSides4 = cellStyle.getBorder();
                // 既存のBorderを取得
                // IV-V1-2-1 修正行
                //boolean top = false, left = false, bottom = true, right = false;
                boolean top = false, left = false, right = false;
                if (cellSides4 != null) {
                    top = cellSides4.isTopDrawFlag();
                    left = cellSides4.isLeftDrawFlag();
                    right = cellSides4.isRightDrawFlag();
                    // bottomは必ずtrue（下側枠線を追加）
                }
                MyBevelBorder newBorder = new MyBevelBorder(BevelBorder.RAISED, top, left, true, right);
                //cellStyle4.setCellBorderSides(cellSides4);
                //cellStyle4.setCellBorder(cellStyle.getCellBorder());
                cellStyle4.setBorder(newBorder);
                // IV-V1-2-1 変更終了
                cellStyle4.setBackground(cellStyle.getBackground());
                cellStyle4.setForeground(cellStyle.getForeground());
                cellStyle4.setHorizontalAlignment(cellStyle.getHorizontalAlignment());
                cellStyle4.setVerticalAlignment(cellStyle.getVerticalAlignment());
                tablerow4.setCellStyleAt(cellStyle4, j);
            } else {
                tablerow4.setCellStyleAt(cellStyle, j);
            }

            //チェックボックスの場合はセルの編集を可能にする
            if (j == 0) {
                BaseCellStyle cellStyle2 = new BaseCellStyle();
                // IV-V1-2-1 削除行
                //cellStyle2.setCellBorderSides(cellStyle.getCellBorderSides());
                // IV-V1-2-1 変更行
                //cellStyle2.setCellBorder(cellStyle.getCellBorder());
                cellStyle2.setBorder(cellStyle.getBorder());
                cellStyle2.setBackground(cellStyle.getBackground());
                cellStyle2.setForeground(cellStyle.getForeground());
                cellStyle2.setHorizontalAlignment(cellStyle.getHorizontalAlignment());
                cellStyle2.setVerticalAlignment(cellStyle.getVerticalAlignment());
                tablerow2.setCellStyleAt(cellStyle2, j);
            } else {
                tablerow2.setCellStyleAt(cellStyle, j);
            }
        }
        columnData.addTableRow(tablerow1);
        columnData.addTableRow(tablerow2);
        columnData.addTableRow(tablerow3);
        columnData.addTableRow(tablerow4);
        // IV-V1-2-1 追加開始
        MyBevelBorder cellBorder = null;
        // IV-V1-2-1 追加終了

        // 対応内容が４行以上の場合
        if (rowGropuSize > 4) {
            for (int m = 4; m < rowGropuSize; m++) {
                BaseTableRow tablerow = new BaseTableRow(TABLE_COLUMN_SIZE);
                // パネルをアイテムに設置
                tablerow.setValueAt(eventDispatcher, 0);
                tablerow.setValueAt(naiyo[m], 16);
                for (int n = 0; n < TABLE_COLUMN_SIZE; n++) {
                    //セルスタイルを作成し以下設定する。
                    BaseCellStyle cellStyle = new BaseCellStyle();
                    //カラムのボーダー設定変数
                    // IV-V1-2-1 削除行
                    //int cellBorderSide = 0;
                    if (n != 16) {
                        // IV-V1-2-1 変更開始
                        //cellBorderSide = cellBorderSide
                                //| JCTableEnum.BORDERSIDE_RIGHT;
                        cellBorder = new MyBevelBorder(BevelBorder.RAISED, false, false, false, true);
                        // IV-V1-2-1 変更終了
                    }
                    if (n != 17) {
                        // IV-V1-2-1 変更開始
                        //cellBorderSide = cellBorderSide
                                //| JCTableEnum.BORDERSIDE_LEFT;
                        cellBorder = new MyBevelBorder(BevelBorder.RAISED, false, true, false, false);
                        // IV-V1-2-1 変更終了
                    }
                    if (m == rowGropuSize - 1) {
                        // IV-V1-2-1 変更開始
                        //cellBorderSide = cellBorderSide | JCTableEnum.BORDERSIDE_BOTTOM;
                        cellBorder = new MyBevelBorder(BevelBorder.RAISED, true, false, false, false);
                        // IV-V1-2-1 変更終了
                    }
                    // IV-V1-2-1 変更開始
                    //cellStyle.setCellBorderSides(cellBorderSide);
                    cellStyle.setBorder(cellBorder);
                    // IV-V1-2-1 変更開始
                    //チェックボックス以外の場合はセルの編集を不可にする
                    cellStyle.setEditable(false);

                    //セル内のレイアウト
                    cellStyle.setVerticalAlignment(BaseLabel.LEFT);

                    //垂直位置を中央に設定
                    cellStyle.setVerticalAlignment(BaseLabel.CENTER);

                    //水平位置の指定
                    cellStyle.setHorizontalAlignment(BaseLabel.LEFT);

                    if (n == 6) {
                        //背景色
                        cellStyle.setBackground(backColor);
                        //前景色(文字色)
                        cellStyle.setForeground(foreColor);
                    }
                    tablerow.setCellStyleAt(cellStyle, n);
                }
                tablerow.setHidden(hiddenFlg);
                columnData.addTableRow(tablerow);
            }
        }
        return columnData;
    }

    /**
     * <p>[概 要] 履歴情報の設定を行います。</p>
     * <p>[詳 細] 詳細情報の設定まで行ってください。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void showHistoryData() {
      // IV-V1-2-1 削除開始
      // テーブル情報をセットします。
      //table1.getCellAreaHandler().setTableCellInfo(new BaseTableCellInfo());

      // スクロールバーの値を取得します。
      //sbVertValue = table1.getVertSB().getValue();
      //sbHorizValue = table1.getHorizSB().getValue();
      // IV-V1-2-1 削除終了

      // スパンレンジ（セルの結合情報）を全て削除します。
      // IV-V1-2-1 削除開始
      //Collection con = table1.getSpannedRanges();
      //if (con != null) {
          //Iterator itr = con.iterator();
          //while (itr.hasNext()) {
              //JCCellRange range = ( JCCellRange )itr.next();
              //table1.removeSpannedRange(range);
          //}
      //}
      // IV-V1-2-1 削除終了
      // IV-V1-2-1 削除行
      //table1.removeAllData();

      // チェックボックスリストをクリア
      checkBoxList.clear();
      taiouRidList.clear();
      hiddenButtonMap.clear();
      
      int[] fixedWidths = {30, 80, 90, 0, 0, 0, 0, 0, 0, 0, 0,
          0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0};
      int[] scrollWidths = {0, 0, 0, 270, 260, 260, 200, 45, 45, 45, 45,
          45, 45, 375, 45, 375, 250, 26, 70, 70, 60, 60, 60, 60, 60, 60};
      
      // ヘッダー用テーブルモデル
      BaseTableDataModel fixedheaderModel = new BaseTableDataModel();
      BaseTableDataModel scrollheaderModel = new BaseTableDataModel();
      
      // データ用テーブルデータモデル
      BaseTableDataModel fixedModel = new BaseTableDataModel();
      BaseTableDataModel scrollModel = new BaseTableDataModel();
      
      // テーブル作成 固定データ
      fixedTable = new BaseTable(fixedModel, fixedWidths);
      // テーブル作成 横スクロールデータ
      scrollTable = new BaseTable(scrollModel, scrollWidths);
      // テーブル作成 固定ヘッダ
      fixedheaderTable = new BaseTable(fixedheaderModel, fixedWidths);
      // テーブル作成 横スクロールヘッダ
      scrollheaderTable = new BaseTable(scrollheaderModel, scrollWidths);
      
      fixedTable.setLocation(12, 104);
      scrollTable.setLocation(212, 104);
      fixedheaderTable.setLocation(12, 20);
      scrollheaderTable.setLocation(212, 20);
      
      fixedheaderTable.setBounds(12, 20, 200, 84);
      
      // ヘッダ作成
      fixedheaderTable.setColumnHeader(createTableHeader());
      scrollheaderTable.setColumnHeader(createTableHeader());
      
      for(int columnNum = 0; columnNum < scrollWidths.length; columnNum++) {
        if(columnNum <= 2) {
          TableColumn column = scrollheaderTable.getColumnModel().getColumn(columnNum);
          column.setMinWidth(0);
          column.setMaxWidth(0);
          column.setPreferredWidth(0);
        }
      }
      
      for(int columnNum = 0; columnNum < scrollWidths.length; columnNum++) {
        if(columnNum <= 2) {
          TableColumn column = scrollTable.getColumnModel().getColumn(columnNum);
          column.setMinWidth(0);
          column.setMaxWidth(0);
          column.setPreferredWidth(0);
        }
      }
      
      for(int columnNum = 0; columnNum < fixedWidths.length; columnNum++) {
        if(columnNum >= 3) {
          TableColumn column = fixedheaderTable.getColumnModel().getColumn(columnNum);
          column.setMinWidth(0);
          column.setMaxWidth(0);
          column.setPreferredWidth(0);
        }
      }
      
      for(int columnNum = 0; columnNum < fixedWidths.length; columnNum++) {
        if(columnNum >= 3) {
          TableColumn column = fixedTable.getColumnModel().getColumn(columnNum);
          column.setMinWidth(0);
          column.setMaxWidth(0);
          column.setPreferredWidth(0);
        }
      }
      
      panel3.add(fixedheaderTable);
      
      fixedTable.getColumnModel().getColumn(0).setCellRenderer(new BaseTableCheckBoxRenderer());
      fixedTable.getColumnModel().getColumn(0).setCellEditor(new DefaultCellEditor(new JCheckBox()));
      SupportInfoTableMouseListener mouseListener = new SupportInfoTableMouseListener();
      fixedTable.addMouseListener(mouseListener);

      // IV-V1-2-1 削除開始
//      // テーブルのカラムヘッダーのスパン(マージ)を設定
//      table1.addSpannedRange(new JCCellRange(0, 0, 3, 0));
//      table1.addSpannedRange(new JCCellRange(0, 1, 3, 1));
//      table1.addSpannedRange(new JCCellRange(0, 2, 3, 2));
//      table1.addSpannedRange(new JCCellRange(0, 4, 3, 4));
//      table1.addSpannedRange(new JCCellRange(0, 13, 3, 13));
//      table1.addSpannedRange(new JCCellRange(0, 15, 3, 15));
//      // CWK2-0057 FC 修正開始
////      table1.addSpannedRange(new JCCellRange(0, 16, 3, 17));
//      table1.addSpannedRange(new JCCellRange(0, 16, 3, 16));
//      table1.addSpannedRange(new JCCellRange(0, 24, 3, 24));
      // IV-V1-2-1 削除終了

      // 対応履歴（リスト）を取得します。
      List dataList = historyList;
      //CWK2-0010PT2 削除開始
//      // 明細部の結合です。
//      int startRow = 0;
//      int endRow = 0;
//      // ヘッダの行数だけスタート行数に加えます。
//      startRow = TABLE_COLUMN_HEDAER.length;
      //CWK2-0010PT2 削除終了

      int styleType = 0;

      if (dataList != null && dataList.size() > 0) {
          // メニューアイテム活性化状態の初期化
          menuItemEnable = new boolean[dataList.size() + 1][COUNT_ITEMS];
          setMenuItemsEnableByBasic();

          //CWK2-0010PT2 追加開始
          int size = dataList.size();
          List rowGroupList = new ArrayList(size);
          //CWK2-0010PT2 追加終了

          for (int i = 0; i < dataList.size(); i++) {
              styleType = 0;
              if (i == 0) {
                  styleType = 1;
              } else if (i == dataList.size() - 1) {
                  styleType = 2;
              }
              SupportHistoryOutputBO historyBO = (SupportHistoryOutputBO) dataList.get(i);
              if (historyBO != null) {
                  // メニューの活性状態を設定します。
                  setMenuItemsEnable(i + 1, historyBO);

                  //CWK2-0010PT2 修正開始
//                  // データをテーブルに表示します。
//                  table1.addTableRowGroup(getGroupRows(historyBO, styleType));
//                  endRow = startRow + INCREMENT_GAP - 1;
//                  // 結合を設定します。
//                  table1.addSpannedRange(new JCCellRange(startRow, 0, endRow, 0));
//                  // スタート行数に行グループの行数を加えます。
//                  startRow += table1.getTableRowGroup(i).getGroupRowCount();

                  // テーブルに表示する行グループを作成しListに追加します。
                  rowGroupList.add(getGroupRows(historyBO, styleType));
                  //CWK2-0010PT2 修正終了
              }
          }
          //CWK2-0010PT2 追加開始
          // Listに含まれる行グループを追加します。
          // IV-V1-2-1 削除行
          //table1.addTableRowGroups(rowGroupList);
          //CWK2-0010PT2 追加終了scrollTable
          
          fixedTable.addTableRowGroups(rowGroupList);
          scrollTable.addTableRowGroups(rowGroupList);
          
      } else {
          // メニューアイテム活性化状態の初期化
          menuItemEnable = new boolean[1][COUNT_ITEMS];
          setMenuItemsEnableByBasic();
      }

      // IV-V1-2-1 削除開始
      // スクロールバーの位置を設定します。
      //table1.getVertSB().setValue(sbVertValue);
      //table1.getHorizSB().setValue(sbHorizValue);
      // IV-V1-2-1 削除終了
      
      //一覧表示用テーブル用のスクロールペインを生成
      // IV-V1-2-1 変更行
      //sPane = new JScrollPane(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED, JScrollPane.HORIZONTAL_SCROLLBAR_ALWAYS);
      sPane = new JScrollPane(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS, JScrollPane.HORIZONTAL_SCROLLBAR_ALWAYS);
      sPane.setLocation(212, 104);
      sPane.setSize(740, 186);
      sPane.setViewportView(scrollTable);
      sPane.getViewport().setBackground(BaseColorConstants.BACK_WIDGETS);
      sPane.setBorder(new LineBorder(Color.BLACK,0));
      sPane.setVisible(true);

      //一覧表示用テーブル用のスクロールペインを生成
      staySPane = new JScrollPane(JScrollPane.VERTICAL_SCROLLBAR_NEVER, JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
      staySPane.setLocation(12, 104);
      staySPane.setSize(200, 169);
      staySPane.setViewportView(fixedTable);
      staySPane.getViewport().setBackground(BaseColorConstants.BACK_WIDGETS);
      staySPane.setBorder(new LineBorder(Color.BLACK,0));
      staySPane.setVisible(true);
      staySPane.setWheelScrollingEnabled(true);

      //ヘッダーテーブル用のスクロールペインを生成
      JScrollPane sPaneHeader = new JScrollPane(JScrollPane.VERTICAL_SCROLLBAR_NEVER, JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
      sPaneHeader.setLocation(212, 20);
      sPaneHeader.setSize(723, 84);
      sPaneHeader.setViewportView(scrollheaderTable);
      sPaneHeader.getViewport().setBackground(BaseColorConstants.BACK_WIDGETS);
      sPaneHeader.setBorder(new LineBorder(Color.BLACK,0));
      sPaneHeader.setVisible(true);
      panel3.add(sPaneHeader,null);
      
      sPane.getHorizontalScrollBar().addAdjustmentListener(e->{
        scrollheaderTable.setLocation(-e.getValue(), scrollheaderTable.getLocation().y);
    });
      sPane.getVerticalScrollBar().addAdjustmentListener(e->{
        fixedTable.setLocation(fixedTable.getLocation().x, -e.getValue());
    });
      staySPane.addMouseWheelListener(e -> {
          JScrollBar bar = sPane.getVerticalScrollBar();
          int rotation = e.getWheelRotation();
          int incriment = bar.getUnitIncrement(e.getWheelRotation());
          int newValue = bar.getValue() + rotation * incriment * 3;
          int max = bar.getMaximum() - bar.getVisibleAmount();
          newValue = Math.max(0, Math.min(newValue, max));
          bar.setValue(newValue);
      });
      
      panel3.add(sPane,null);
      panel3.add(staySPane,null);

    }

    /**
     * <p>[概 要] 対応番号ラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応番号ラベル
     */
    private BaseLabel getLabel1() {
        if (label1 == null) {
            label1 = new BaseLabel();
            label1.setBounds(10, 20, 65, 25);
            label1.setText("対応番号：");
        }
        return label1;
    }

    /**
     * <p>[概 要] 対応番号テキストフィールドを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応番号テキストフィールド
     */
    private BaseTextField getText1() {
        if (text1 == null) {
            text1 = new BaseTextField();
            text1.setBounds(85, 20, 80, 25);
            text1.setEditable(false);
            text1.setLimitLen(11, false);
            defaultForeColor = text1.getForeground();
            defaultBackColor = text1.getBackground();
        }
        return text1;
    }

    /**
     * <p>[概 要] 情報種別ラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 情報種別ラベル
     */
    private BaseLabel getLabel2() {
        if (label2 == null) {
            label2 = new BaseLabel();
            label2.setBounds(200, 20, 65, 25);
            label2.setText("情報種別：");
        }
        return label2;
    }

    /**
     * <p>[概 要] 情報種別テキストフィールドを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 情報種別テキストフィールド
     */
    private BaseTextField getText2() {
        if (text2 == null) {
            text2 = new BaseTextField();
            text2.setBounds(265, 20, 80, 25);
            text2.setEditable(false);
            text2.setLimitLen(100, false);
        }
        return text2;
    }

    /**
     * <p>[概 要] 情報区分ラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 情報区分ラベル
     */
    private BaseLabel getLabel3() {
        if (label3 == null) {
            label3 = new BaseLabel();
            label3.setBounds(360, 20, 65, 25);
            label3.setText("情報区分：");
        }
        return label3;
    }

    /**
     * <p>[概 要] 情報区分テキストフィールドを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 情報区分テキストフィールド
     */
    private BaseTextField getText3() {
        if (text3 == null) {
            text3 = new BaseTextField();
            text3.setBounds(425, 20, 40, 25);
            text3.setEditable(false);
            text3.setLimitLen(100, false);
        }
        return text3;
    }

    /**
     * <p>[概 要] 監視対象テキストフィールドを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視対象テキストフィールド
     */
    private BaseTextField getText3a() {
        if (text3a == null) {
            text3a = new BaseTextField();
            text3a.setBounds(467, 20, 80, 25);
            text3a.setEditable(false);
            text3a.setLimitLen(100, false);
        }
        return text3a;
    }

    /**
     * <p>[概 要] ＦＤＣラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ＦＤＣラベル
     */
    private BaseLabel getLabel4() {
        if (label4 == null) {
            label4 = new BaseLabel();
            label4.setBounds(555, 20, 50, 25);
            label4.setText("ＦＤＣ：");
        }
        return label4;
    }

    /**
     * <p>[概 要] ＦＤＣテキストフィールドを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ＦＤＣテキストフィールド
     */
    private BaseTextField getText4() {
        if (text4 == null) {
            text4 = new BaseTextField();
            text4.setBounds(605, 20, 40, 25);
            text4.setEditable(false);
            text4.setLimitLen(100, false);
        }
        return text4;
    }

    /**
     * <p>[概 要] メーカ公開ラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return メーカ公開ラベル
     */
    private BaseLabel getLabel5() {
        if (label5 == null) {
            label5 = new BaseLabel();
            label5.setBounds(655, 20, 75, 25);
            label5.setText("メーカ公開：");
        }
        return label5;
    }

    /**
     * <p>[概 要] メーカ公開テキストフィールドを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return メーカ公開テキストフィールド
     */
    private BaseTextField getText5() {
        if (text5 == null) {
            text5 = new BaseTextField();
            text5.setBounds(730, 20, 40, 25);
            text5.setEditable(false);
            text5.setLimitLen(100, false);
        }
        return text5;
    }

    /**
     * <p>[概 要] ＥＮＧ設置ラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ＥＮＧ設置ラベル
     */
    private BaseLabel getLabel6() {
        if (label6 == null) {
            label6 = new BaseLabel();
            label6.setBounds(780, 20, 75, 25);
            label6.setText("ＥＮＧ設置：");
        }
        return label6;
    }

    /**
     * <p>[概 要] ＥＮＧ設置テキストフィールドを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ＥＮＧ設置テキストフィールド
     */
    private BaseTextField getText6() {
        if (text6 == null) {
            text6 = new BaseTextField();
            text6.setBounds(855, 20, 80, 25);
            text6.setEditable(false);
            text6.setLimitLen(100, false);
        }
        return text6;
    }

    /**
     * <p>[概 要] エリアラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return エリアラベル
     */
    private BaseLabel getLabel7() {
        if (label7 == null) {
            label7 = new BaseLabel();
            label7.setBounds(10, 55, 50, 25);
            label7.setText("エリア：");
        }
        return label7;
    }

    /**
     * <p>[概 要] エリアテキストフィールドを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return エリアテキストフィールド
     */
    private BaseTextField getText7() {
        if (text7 == null) {
            text7 = new BaseTextField();
            text7.setBounds(85, 55, 80, 25);
            text7.setEditable(false);
            text7.setLimitLen(100, false);
        }
        return text7;
    }

    /**
     * <p>[概 要] 県域ラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 県域ラベル
     */
    private BaseLabel getLabel8() {
        if (label8 == null) {
            label8 = new BaseLabel();
            label8.setBounds(175, 55, 40, 25);
            label8.setText("県域：");
        }
        return label8;
    }

    /**
     * <p>[概 要] 県域テキストフィールドを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 県域テキストフィールド
     */
    private BaseTextField getText8() {
        if (text8 == null) {
            text8 = new BaseTextField();
            text8.setBounds(215, 55, 80, 25);
            text8.setEditable(false);
            text8.setLimitLen(100, false);
        }
        return text8;
    }

    /**
     * <p>[概 要] サービスセンタラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return サービスセンタラベル
     */
    private BaseLabel getLabel9() {
        if (label9 == null) {
            label9 = new BaseLabel();
            label9.setBounds(305, 55, 100, 25);
            label9.setText("サービスセンタ：");
        }
        return label9;
    }

    /**
     * <p>[概 要] サービスセンタテキストフィールドを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return サービスセンタテキストフィールド
     */
    private BaseTextField getText9() {
        if (text9 == null) {
            text9 = new BaseTextField();
            text9.setBounds(405, 55, 140, 25);
            text9.setEditable(false);
            text9.setLimitLen(100, false);
        }
        return text9;
    }

    /**
     * <p>[概 要] ビルラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビルラベル
     */
    private BaseLabel getLabel10() {
        if (label10 == null) {
            label10 = new BaseLabel();
            label10.setBounds(555, 55, 40, 25);
            label10.setText("ビル：");
        }
        return label10;
    }

    /**
     * <p>[概 要] ビルテキストフィールドを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビルテキストフィールド
     */
    private BaseTextField getText10() {
        if (text10 == null) {
            text10 = new BaseTextField();
            // CWK2-0148 FC 修正開始
//            text10.setBounds(595, 55, 184, 25);
            text10.setBounds(595, 55, 252, 25);
            // CWK2-0148 FC 修正終了
            text10.setEditable(false);
            // CWK2-0148 FC 修正開始
//            text10.setLimitLen(26, false);
            text10.setLimitLen(40, false);
            // CWK2-0148 FC 修正終了
        }
        return text10;
    }

    /**
     * <p>[概 要] 特定作業中テキストボックスを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 特定作業中テキストボックス
     */
    private BaseTextField getText10a() {

        if (text10a == null) {
            text10a = new BaseTextField();
            text10a.setLimitLen(10, false);
            text10a.setHorizontalAlignment(BaseTextField.CENTER);
            text10a.setBounds(865, 55, 65, 25);
            text10a.setVisible(false);
            text10a.setEditable(false);
            text10a.setText("特定作業");
            text10a.setFont(new Font("ＭＳ ゴシック", Font.BOLD, 12));
            text10a.setForeground(ScreenColorConstants.CHAR_SPE_WORK);
            text10a.setAlignmentX(Component.CENTER_ALIGNMENT);
        }


        return text10a;
    }

    /**
     * <p>[概 要] フロアラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return フロアラベル
     */
    private BaseLabel getLabel11() {
        if (label11 == null) {
            label11 = new BaseLabel();
            label11.setBounds(10, 90, 50, 25);
            label11.setText("フロア：");
        }
        return label11;
    }

    /**
     * <p>[概 要] フロアテキストフィールドを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return フロアテキストフィールド
     */
    private BaseTextField getText11() {
        if (text11 == null) {
            text11 = new BaseTextField();
            text11.setBounds(85, 90, 260, 25);
            text11.setEditable(false);
            text11.setLimitLen(100, false);
        }
        return text11;
    }

    /**
     * <p>[概 要] 設備・号器ラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設備・号器ラベル
     */
    private BaseLabel getLabel12() {
        if (label12 == null) {
            label12 = new BaseLabel();
            label12.setBounds(10, 125, 75, 25);
            label12.setText("設備・号器：");
        }
        return label12;
    }

    /**
     * <p>[概 要] 設備・号器テキストフィールドを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設備・号器テキストフィールド
     */
    private BaseTextField getText12() {
        if (text12 == null) {
            text12 = new BaseTextField();
            // CWK2-0148 FC 修正開始
//            text12.setBounds(85, 125, 525, 25);
            text12.setBounds(85, 125, 522, 25);
            // CWK2-0148 FC 修正終了
            text12.setEditable(false);
            // CWK2-0148 FC 修正開始
//            text12.setLimitLen(100, false);
            text12.setLimitLen(85, false);
            // CWK2-0148 FC 修正終了
        }
        return text12;
    }

    /**
     * <p>[概 要] 発生日時ラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 発生日時ラベル
     */
    private BaseLabel getLabel13() {
        if (label13 == null) {
            label13 = new BaseLabel();
            label13.setBounds(355, 90, 65, 25);
            label13.setText("発生日時：");
        }
        return label13;
    }

    /**
     * <p>[概 要] 発生日時テキストフィールドを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 発生日時テキストフィールド
     */
    private BaseTextField getText13() {
        if (text13 == null) {
            text13 = new BaseTextField();
            //v2_2-15変更行
            //text13.setBounds(420, 90, 130, 25);
            text13.setBounds(420, 90, 135, 25);
            text13.setEditable(false);
            text13.setLimitLen(100, false);
        }
        return text13;
    }

    /**
     * <p>[概 要] 復旧日時ラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 復旧日時ラベル
     */
    private BaseLabel getLabel14() {
        if (label14 == null) {
            label14 = new BaseLabel();
            //v2_2-15変更行
            //label14.setBounds(560, 90, 65, 25);
            label14.setBounds(565, 90, 70, 25);
            label14.setText("復旧日時：");
        }
        return label14;
    }

    /**
     * <p>[概 要] 復旧日時テキストフィールドを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 復旧日時テキストフィールド
     */
    private BaseTextField getText14() {
        if (text14 == null) {
            text14 = new BaseTextField();
            //v2_2-15変更行
            //text14.setBounds(625, 90, 130, 25);
            text14.setBounds(630, 90, 135, 25);
            text14.setEditable(false);
            text14.setLimitLen(100, false);
        }
        return text14;
    }

    /**
     * <p>[概 要] 警報種別ラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報種別ラベル
     */
    private BaseLabel getLabel15() {
        if (label15 == null) {
            label15 = new BaseLabel();
            label15.setBounds(10, 160, 65, 25);
            label15.setText("警報種別：");
        }
        return label15;
    }

    /**
     * <p>[概 要] 警報種別テキストフィールドを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報種別テキストフィールド
     */
    private BaseTextField getText15() {
        if (text15 == null) {
            text15 = new BaseTextField();
            text15.setBounds(85, 160, 115, 25);
            text15.setEditable(false);
            text15.setLimitLen(18, false);
        }
        return text15;
    }

    /**
     * <p>[概 要] 警報内容ラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報内容ラベル
     */
    private BaseLabel getLabel16() {
        if (label16 == null) {
            label16 = new BaseLabel();
            label16.setBounds(220, 160, 65, 25);
            label16.setText("警報内容：");
        }
        return label16;
    }

    /**
     * <p>[概 要] 警報内容テキストフィールドを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報内容テキストフィールド
     */
    private BaseTextField getText16() {
        if (text16 == null) {
            text16 = new BaseTextField();
            text16.setBounds(285, 160, 200, 25);
            text16.setEditable(false);
            text16.setLimitLen(100, false);
        }
        return text16;
    }

    /**
     * <p>[概 要] 対応分類ラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応分類ラベル
     */
    private BaseLabel getLabel17() {
        if (label17 == null) {
            label17 = new BaseLabel();
            label17.setBounds(505, 160, 65, 25);
            label17.setText("対応分類：");
        }
        return label17;
    }

    /**
     * <p>[概 要] 対応分類テキストフィールドを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応分類テキストフィールド
     */
    private BaseTextField getText17() {
        if (text17 == null) {
            text17 = new BaseTextField();
            text17.setBounds(570, 160, 200, 25);
            text17.setEditable(false);
            text17.setLimitLen(100, false);
        }
        return text17;
    }

    /**
     * <p>[概 要] ０報連絡ラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ０報連絡ラベル
     */
    private BaseLabel getLabel18() {
        if (label18 == null) {
            label18 = new BaseLabel();
            label18.setBounds(30, 23, 55, 25);
            label18.setText("０報連絡");
        }
        return label18;
    }

    /**
     * <p>[概 要] ０報連絡テキストフィールドを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ０報連絡テキストフィールド
     */
    private BaseTextArea getText18() {
        if (text18 == null) {
            text18 = new BaseTextArea();
            text18.setBounds(90, 20, 45, 40);
            text18.getTextArea().setEditable(false);
            text18.setAlignmentX(Component.CENTER_ALIGNMENT);
            text18.setAlignmentY(Component.CENTER_ALIGNMENT);
            text18.getTextArea().setAlignmentX(Component.CENTER_ALIGNMENT);
            text18.getTextArea().setAlignmentY(Component.CENTER_ALIGNMENT);
        }
        return text18;
    }

    /**
     * <p>[概 要] 電力会社ラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 電力会社連絡ラベル
     */
    private BaseLabel getLabel19() {
        if (label19 == null) {
            label19 = new BaseLabel();
            label19.setBounds(160, 23, 65, 25);
            label19.setText("電力会社");
        }
        return label19;
    }

    /**
     * <p>[概 要] 電力会社連絡ラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 電力会社連絡ラベル
     */
    private BaseLabel getLabel19a() {
        if (label19a == null) {
            label19a = new BaseLabel();
            label19a.setBounds(170, 35, 40, 25);
            label19a.setText("連絡");
        }
        return label19a;
    }

    /**
     * <p>[概 要] 電力会社連絡テキストフィールドを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 電力会社連絡テキストフィールド
     */
    private BaseTextArea getText19() {
        if (text19 == null) {
            text19 = new BaseTextArea();
            text19.setBounds(220, 20, 45, 40);
            text19.getTextArea().setEditable(false);
            text19.setAlignmentX(Component.CENTER_ALIGNMENT);
            text19.setAlignmentY(Component.CENTER_ALIGNMENT);
            text19.setLimitLen(100);
        }
        return text19;
    }

    /**
     * <p>[概 要] 駆付けラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 駆付けラベル
     */
    private BaseLabel getLabel20() {
        if (label20 == null) {
            label20 = new BaseLabel();
            label20.setBounds(290, 23, 45, 25);
            label20.setText("駆付け");
        }
        return label20;
    }

    /**
     * <p>[概 要] 要請ラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 要請ラベル
     */
    private BaseLabel getLabel20a() {
        if (label20a == null) {
            label20a = new BaseLabel();
            label20a.setBounds(295, 35, 40, 25);
            label20a.setText("要請");
        }
        return label20a;
    }

    /**
     * <p>[概 要] 駆付け要請テキストフィールドを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 駆付け要請テキストフィールド
     */
    private BaseTextArea getText20() {
        if (text20 == null) {
            text20 = new BaseTextArea();
            text20.setBounds(340, 20, 45, 40);
            text20.getTextArea().setEditable(false);
            text20.setAlignmentX(Component.CENTER_ALIGNMENT);
            text20.setAlignmentY(Component.CENTER_ALIGNMENT);
            text20.setLimitLen(100);
        }
        return text20;
    }

    /**
     * <p>[概 要] 駆付ラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 駆付ラベル
     */
    private BaseLabel getLabel21() {
        if (label21 == null) {
            label21 = new BaseLabel();
            label21.setBounds(415, 23, 50, 25);
            label21.setText("駆付け");
        }
        return label21;
    }

    /**
     * <p>[概 要] 駆付テキストフィールドを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 駆付テキストフィールド
     */
    private BaseTextArea getText21() {
        if (text21 == null) {
            text21 = new BaseTextArea();
            text21.setBounds(465, 20, 45, 40);
            text21.getTextArea().setEditable(false);
            text21.setAlignmentX(Component.CENTER_ALIGNMENT);
            text21.setAlignmentY(Component.CENTER_ALIGNMENT);
            text21.setLimitLen(100);
        }
        return text21;
    }

    /**
     * <p>[概 要] 修理措置ラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 修理措置ラベル
     */
    private BaseLabel getLabel22() {
        if (label22 == null) {
            label22 = new BaseLabel();
            label22.setBounds(535, 23, 55, 25);
            label22.setText("修理措置");
        }
        return label22;
    }

    /**
     * <p>[概 要] 修理措置テキストフィールドを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 修理措置テキストフィールド
     */
    private BaseTextArea getText22() {
        if (text22 == null) {
            text22 = new BaseTextArea();
            text22.setBounds(595, 20, 45, 40);
            text22.getTextArea().setEditable(false);
            text22.setAlignmentX(Component.CENTER_ALIGNMENT);
            text22.setAlignmentY(Component.CENTER_ALIGNMENT);
            text22.setLimitLen(100);
        }
        return text22;
    }

    /**
     * <p>[概 要] 終報連絡ラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 終報連絡ラベル
     */
    private BaseLabel getLabel23() {
        if (label23 == null) {
            label23 = new BaseLabel();
            label23.setBounds(665, 23, 55, 25);
            label23.setText("終報連絡");
        }
        return label23;
    }

    /**
     * <p>[概 要] 終報連絡テキストフィールドを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 終報連絡テキストフィールド
     */
    private BaseTextArea getText23() {
        if (text23 == null) {
            text23 = new BaseTextArea();
            text23.setBounds(725, 20, 45, 40);
            text23.getTextArea().setEditable(false);
            text23.setAlignmentX(Component.CENTER_ALIGNMENT);
            text23.setAlignmentY(Component.CENTER_ALIGNMENT);
            text23.setLimitLen(100);
        }
        return text23;
    }

    /**
     * <p>[概 要] 最終検査ラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 最終検査ラベル
     */
    private BaseLabel getLabel24() {
        if (label24 == null) {
            label24 = new BaseLabel();
            label24.setBounds(795, 23, 55, 25);
            label24.setText("最終検査");
        }
        return label24;
    }

    /**
     * <p>[概 要] 最終検査テキストフィールドを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 最終検査テキストフィールド
     */
    private BaseTextArea getText24() {
        if (text24 == null) {
            text24 = new BaseTextArea();
            text24.setBounds(855, 20, 45, 40);
            text24.getTextArea().setEditable(false);
            text24.setAlignmentX(Component.CENTER_ALIGNMENT);
            text24.setAlignmentY(Component.CENTER_ALIGNMENT);
            text24.setLimitLen(100);
        }
        return text24;
    }

    /**
     * <p>[概 要] SC引継ラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] v2_2-50追加</p>
     * @return SC引継ラベル
     */
    private BaseLabel getLabel27() {
        if (label27 == null) {
            label27 = new BaseLabel();
            label27.setBounds(665, 125, 65, 25);
            label27.setText("ＳＣ引継：");
        }
        return label27;
    }

    /**
     * <p>[概 要] SC引継テキストフィールドを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] v2_2-50追加</p>
     * @return SC引継テキストフィールド
     */
    private BaseTextField getText27() {
        if (text27 == null) {
            text27 = new BaseTextField();
            text27.setBounds(730, 125, 40, 25);
            text27.setEditable(false);
            text27.setLimitLen(100, false);
            text27.setForeground(defaultForeColor);
            text27.setBackground(defaultBackColor);
        }
        return text27;
    }

    /**
     * <p>[概 要] OPC表示ラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] v2_2-32追加</p>
     * @return OPC表示ラベル
     */
    private BaseLabel getLabel28() {
        if (label28 == null) {
            label28 = new BaseLabel();
            label28.setBounds(780, 125, 75, 25);
            label28.setText("ＯＰＣ表示：");
        }
        return label28;
    }

    /**
     * <p>[概 要] OPC表示テキストフィールドを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] v2_2-32追加</p>
     * @return OPC表示テキストフィールド
     */
    private BaseTextField getText28() {
        if (text28 == null) {
            text28 = new BaseTextField();
            text28.setBounds(855, 125, 40, 25);
            text28.setEditable(false);
            text28.setLimitLen(100, false);
            text28.setForeground(defaultForeColor);
            text28.setBackground(defaultBackColor);
        }
        return text28;
    }

    /**
     * <p>[概 要] 対応ボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return BaseButton 対応ボタン
     */
    private BaseButton getButton1() {
        if (button1 == null) {
            button1 = new BaseButton();
            button1.setBounds(10, 5, 110, 25);
            button1.setText("対応　▼");
            button1.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    supportPopupMenu.show(getButton1(), 0, getButton1().getHeight());
                }
            });
        }
        return button1;
    }

    /**
     * <p>[概 要] 情報ボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return BaseButton 情報ボタン
     */
    private BaseButton getButton2() {
        if (button2 == null) {
            button2 = new BaseButton();
            button2.setBounds(130, 5, 110, 25);
            button2.setText("情報　▼");
            button2.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    jyouhouPopupMenu.show(getButton2(), 0, getButton2().getHeight());
                }
            });
        }
        return button2;
    }

    /**
     * <p>[概 要] 連絡ボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return BaseButton 連絡ボタン
     */
    // IV-V1-2-1 削除開始
//    private BaseButton getButton3() {
//        if (button3 == null) {
//            button3 = new BaseButton();
//            button3.setBounds(250, 5, 110, 25);
//            button3.setText("連絡　▼");
//            button3.addActionListener(new ActionListener() {
//                public void actionPerformed(ActionEvent e) {
//                    rennrakuPopupMenu.show(getButton3(), 0, getButton3().getHeight());
//                }
//            });
//
//        }
//        return button3;
//    }
    // IV-V1-2-1 削除終了
    /**
     * <p>[概 要] 印刷ボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return BaseButton 印刷ボタン
     */
    private BaseButton getButton4() {
        if (button4 == null) {
            button4 = new BaseButton();
            button4.setBounds(620, 5, 110, 25);
            button4.setText("印刷");
            button4.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent event) {
                    runSupportInftoPrint();
                }
            });
        }
        return button4;
    }

    /**
     * <p>[概 要] ファイル出力ボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return BaseButton ファイル出力ボタン
     */
    private BaseButton getButton5() {
        if (button5 == null) {
            button5 = new BaseButton();
            button5.setBounds(740, 5, 110, 25);
            button5.setText("ファイル出力");
            button5.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent event) {
                    runSupportInftoFileOutput();
                }
            });
        }
        return button5;
    }

    /**
     * <p>[概 要] 再表示ボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return BaseButton 再表示ボタン
     */
    private BaseButton getButton6() {
        if (button6 == null) {
            button6 = new BaseButton();
            button6.setBounds(860, 5, 110, 25);
            button6.setText("再表示");
            button6.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    doRefreshAction(true);
                }
            });
        }
        return button6;
    }
    
    // IV-V1-2-3 追加開始
    /**
     * <p>[概 要] 対応検索ボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return BaseButton 対応検索ボタン
     */
    private BaseButton getButton8() {
        if (button8 == null) {
            button8 = new BaseButton();
            button8.setBounds(250, 5, 110, 25);
            button8.setText("対応検索");
            button8.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent event) {
                  runsupportInfoSearchFileOutput();
                }
            });
        }
        return button8;
    }
    // IV-V1-2-3 追加終了

    /**
     * <p>[概 要] 再表示を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public void doRefreshAction() {
        doRefreshAction(false);
    }

    /**
     * <p>[概 要] 再表示を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param dialogFlg ダイアログの表示・非表示フラグ
     */
    public void doRefreshAction(boolean dialogFlg) {
        if (!setDisplayOn(true) && this.isDisplayable() && this.isEnabled()) {
            //スレッドを終了させます。
            if (refreshDisp != null) {
                refreshDisp.cancel();
                refreshDisp = null;
            }
            if (myTimer != null) {
                myTimer.cancel();
                myTimer = null;
            }
            getInitData(dialogFlg);
        }
    }

    /**
     * <p>[概 要] 閉じるボタンを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return BaseButton 閉じるボタン
     */
    private BaseButton getButton7() {
        if (button7 == null) {
            button7 = new BaseButton();
            button7.setLocation(860, 620);
            button7.setText("閉じる");
            button7.addActionListener(new CloseButtonActionAdapter(this));
        }
        return button7;
    }

    /**
     * <p>[概 要] 処理中ラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 処理中ラベル
     */
    private BaseLabel getLabel25() {
        if (label25 == null) {
            label25 = new BaseLabel();
            label25.setBounds(20, 620, 125, 25);
            label25.setText(null);
            label25.setVisible(false);
        }
        return label25;
    }

    /**
     * <p>[概 要] 処理中ラベルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 処理中ラベル
     */
    private BaseLabel getLabel26() {
        if (label26 == null) {
            label26 = new BaseLabel();
            label26.setBounds(145, 620, 730, 25);
            label26.setText(null);
            label26.setVisible(false);
        }
        return label26;
    }

    /** ********************対応メニュー*************************** */

    /**
     * <p>[概 要] 対応のポップアップメニューを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応のポップアップメニュー
     */
    private BasePopupMenu getTaiouPopupMenu() {
        if (supportPopupMenu == null) {
            supportPopupMenu = new BasePopupMenu();
            //v2_2-50変更開始
            //supportPopupMenu.add(getTaiouOverMenuItem());
            //supportPopupMenu.add(getTaiouAgianMenuItem());
            //CWK2-0141SP 追加開始
            //supportPopupMenu.add(getSupportOpcChangeOnMenuItem());
            //supportPopupMenu.add(getSupportOpcChangeOffMenuItem());
            //CWK2-0141SP 追加終了
            //supportPopupMenu.add(getAramMenuItem());
            //supportPopupMenu.add(getfDCMenuItem());
            //supportPopupMenu.add(getMakerOpenMenuItem());
            //supportPopupMenu.add(getHistoryhandIntoMenuItem());
            //supportPopupMenu.add(getHistoryEventAddMenuItem());
            //supportPopupMenu.add(getHistoryChgMenuItem());
            //supportPopupMenu.add(getHistoryDelMenuItem());
            //supportPopupMenu.add(getRelatedFileMenuItem());
            supportPopupMenu.add(getHistoryhandIntoMenuItem());
            supportPopupMenu.add(getHistoryEventAddMenuItem());
            supportPopupMenu.add(getHistoryChgMenuItem());
            supportPopupMenu.add(getHistoryDelMenuItem());
            supportPopupMenu.add(getSupportOpcChangeOnMenuItem());
            supportPopupMenu.add(getSupportOpcChangeOffMenuItem());
            supportPopupMenu.add(getTaiouOverMenuItem());
            supportPopupMenu.add(getTaiouAgianMenuItem());
            supportPopupMenu.add(getSCHikitsugiMenuItem());
            // v3_2-35 削除行
            //supportPopupMenu.add(getAramMenuItem());
            // v4-3-3 削除行
            //supportPopupMenu.add(getfDCMenuItem());
            // IV-V1-2-1 削除行
            //supportPopupMenu.add(getMakerOpenMenuItem());
            supportPopupMenu.add(getRelatedFileMenuItem());
            //v2_2-50変更完了

            supportPopupMenu.addPopupMenuListener(new PopupMenuListener() {

                public void popupMenuWillBecomeVisible(PopupMenuEvent e) {
                    menuCount++;
                }

                public void popupMenuWillBecomeInvisible(PopupMenuEvent e) {
                    menuCount--;
                }

                public void popupMenuCanceled(PopupMenuEvent e) {
                }
            });
        }
        return supportPopupMenu;
    }

    /**
     * <p>[概 要] 再対応メニューアイテムを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 再対応メニューアイテム
     */
    private BaseMenuItem getTaiouAgianMenuItem() {
        if (taiouAgianMenuItem == null) {
            taiouAgianMenuItem = new BaseMenuItem();
            taiouAgianMenuItem.setText("再対応");
            taiouAgianMenuItem.setSize(110, 25);
            taiouAgianMenuItem.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    // 激甚フラグチェック
                    if (isGekijin(paramCP.getOpcSbtCd())) {
                        return;
                    }
                    execSupportRedo();
                }
            });
        }
        return taiouAgianMenuItem;

    }

    //CWK2-0141SP 追加開始
    /**
     * <p>[概 要] ＯＰＣ表示メニューアイテムを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0141SP対応により追加。</p>
     * @return ＯＰＣ表示メニューアイテム
     */
    private BaseMenuItem getSupportOpcChangeOnMenuItem() {
        if (supportOpcChangeOnMenuItem == null) {
            supportOpcChangeOnMenuItem = new BaseMenuItem();
            supportOpcChangeOnMenuItem.setText("ＯＰＣ表示");
            supportOpcChangeOnMenuItem.setSize(110, 25);
            supportOpcChangeOnMenuItem.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    // 激甚フラグチェック
                    if (isGekijin(paramCP.getOpcSbtCd())) {
                        return;
                    }
                    supportOpcChange(OpcHyoujiFlgConstants.HYOUJI);
                }
            });
        }
        return supportOpcChangeOnMenuItem;

    }
    //CWK2-0141SP 追加終了

    //CWK2-0141SP 追加開始
    /**
     * <p>[概 要] ＯＰＣ非表示メニューアイテムを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0141SP対応により追加。</p>
     * @return ＯＰＣ非表示メニューアイテム
     */
    private BaseMenuItem getSupportOpcChangeOffMenuItem() {
        if (supportOpcChangeOffMenuItem == null) {
            supportOpcChangeOffMenuItem = new BaseMenuItem();
            supportOpcChangeOffMenuItem.setText("ＯＰＣ非表示");
            supportOpcChangeOffMenuItem.setSize(110, 25);
            supportOpcChangeOffMenuItem.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    // 激甚フラグチェック
                    if (isGekijin(paramCP.getOpcSbtCd())) {
                        return;
                    }
                    supportOpcChange(OpcHyoujiFlgConstants.HIHYOUJI);
                }
            });
        }
        return supportOpcChangeOffMenuItem;

    }
    //CWK2-0141SP 追加終了

    /**
     * <p>[概 要] アラームのメニューアイテムを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] v3_2-35 削除</p>
     * @return アラームのメニューアイテム
     */
    //private BaseMenuItem getAramMenuItem() {
    //    if (aramMenuItem == null) {
    //        aramMenuItem = new BaseMenuItem();
    //        aramMenuItem.setText("アラーム");
    //        aramMenuItem.setSize(110, 25);
    //        final AbstractFrame pframe = this;
    //        aramMenuItem.addActionListener(new ActionListener() {
    //            public void actionPerformed(ActionEvent e) {
                    // CWK2-0019 FC 修正開始
//                    AlarmSetupListCL frame = new AlarmSetupListCL();
                    // CWK2-0019 FC 修正終了
    //                AlarmSetParamCP cp = new AlarmSetParamCP();

                    // 東西ＯＰＣ区分ＣＤ
    //                cp.setWeOpcFlg(resData.getOpssbtCd());

                    // ブロック支店コード
    //                cp.setSitenCd(resData.getSitenCd());

                    // エリア
    //                cp.setSitenNm(resData.getSitenNm());

                    // 県域支店コード
    //                cp.setEigyoCd(resData.getEigyoCd());

                    // 県域
    //                cp.setEigyoNm(resData.getEigyoNm());

                    // サービスセンタコード
    //                cp.setScCd(resData.getScCd());

                    // サービスセンタ
    //                cp.setScNm(resData.getScNm());

                    // ビルID
    //                cp.setBillId(resData.getBillId());

                    // ビル
    //                cp.setBillNm(resData.getBillTaNm());

                    // ビルランク
    //                cp.setBilRank(resData.getBlrankNm());

                    // フロア
    //                cp.setFloorNm(resData.getFloorTaNm());

                    // 監視設備ＩＤ
    //                cp.setSotiId(resData.getSotiId());

                    // 設備
    //                String setubi1 = StringUtil.toEmptyString(resData.getTaiouSotNm());
    //                String setubi2 = StringUtil.toEmptyString(resData.getSotNm2());
    //                cp.setSotiNm(setubi1 + " " + setubi2);

                    // 号器
    //                cp.setGoki(resData.getGoki());

                    // 資産管理会社CD
    //                cp.setSisnkaiCd(resData.getSisnkaiSotaCd());

                    // 資産管理会社
    //                cp.setSisnkaiNm(resData.getSisnkaiTaNm());

                    // 対応基本ID
    //                cp.setTaiouId(resData.getTaiouId());

                    // 対応番号
    //                cp.setTaiouNo(resData.getTaiouNo());

                    // CWK2-0019 FC 追加開始
    //                AlarmSetupListCL frame = null;
    //                try {
    //                    frame = (AlarmSetupListCL)FrameFactory.createOrDialog(
    //                            SupportInfoCL.this,
    //                            AlarmSetupListCL.class,
    //                            cp);
    //                } catch (AlreadyCreatedException e1) {
                        // 他で既に開かれている。
    //                    return;
    //                } catch (TransitionException e1) {
    //                    // ログ出力、ダイアログ表示は共通部品で実施。
    //                    return;
    //                }
                    // CWK2-0019 FC 追加終了
                    //アラーム設定一覧画面へ遷移します。
    //                try {
    //                    if (MHH.isDebug()) {
    //                        MHH.debug("[対応情報詳細画面]⇒[アラーム設定一覧画面]: " + cp);
    //                    }
    //                    frame.setVisible(true);
    //                    frame.receiveParameter(pframe, cp);
    //                } catch (Exception ex) {
    //                    writeErrorLog(ex);
    //                    frame.setVisible(false);
    //                    frame.dispose();
    //                }
    //            }
    //        });
    //    }
    //    return aramMenuItem;
    //}

    /**
     * <p>[概 要] FDCメニューアイテムを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2009/09/01 v4-3-3 削除。</p>
     * @return FDCメニューアイテム
     */
    //private BaseMenuItem getfDCMenuItem() {
    //    if (fDCMenuItem == null) {
    //        fDCMenuItem = new BaseMenuItem();
    //        fDCMenuItem.setText("FDC");
    //        fDCMenuItem.setSize(110, 25);
    //        final AbstractFrame pframe = this;
    //        fDCMenuItem.addActionListener(new ActionListener() {
    //            public void actionPerformed(ActionEvent e) {
    //                // 激甚フラグチェック
    //                if (isGekijin(paramCP.getOpcSbtCd())) {
    //                    return;
    //                }
    //
    //                TroubleCardListCL frame = new TroubleCardListCL();
    //                TroubleCardListCP cp = new TroubleCardListCP();
    //                // 東西OPC識別CD
    //                cp.setOpcSbtCd(resData.getOpssbtCd());
    //
    //                // 対応基本ID
    //                cp.setTaiouId(resData.getTaiouId());
    //
    //                // 対応基本番号
    //                cp.setTaiouNo(resData.getTaiouNo());
    //
    //                // ブロック支店CD
    //                cp.setSitenCd(resData.getSitenCd());
    //
    //                // エリア
    //                cp.setArea(resData.getSitenNm());
    //
    //                // 県域支店CD
    //                cp.setEigyoCd(resData.getEigyoCd());
    //
    //                // 県域名称
    //                cp.setKeniki(resData.getEigyoNm());
    //
    //                // サービスセンタCD
    //                cp.setScCd(resData.getScCd());
    //
    //                // サービスセンタ名称
    //                cp.setSc(resData.getScNm());
    //
    //                // ビルID
    //                cp.setBillId(resData.getBillId());
    //
    //                // ビル名称
    //                //CWK2-0019PT2 修正開始
    //                //cp.setBill(resData.getBillTaNm());
    //                cp.setBill(StringUtil.ltrim(resData.getBlrankNm() + resData.getBillTaNm()));
    //                //CWK2-0019PT2 修正終了
    //
    //                // フロアCD
    //                cp.setFloorCd(resData.getFloorCd());
    //
    //                // フロア
    //                cp.setFloor(resData.getFloorTaNm());
    //
    //                // 監視装置ＩＤ
    //                cp.setKanshiSetubiId(resData.getSotiId());
    //
    //                // 設備
    //                String setubi1 = StringUtil.toEmptyString(resData.getTaiouSotNm());
    //                String setubi2 = StringUtil.toEmptyString(resData.getSotNm2());
    //                cp.setSetubi(setubi1 + " " + setubi2);
    //
    //                // 号器
    //                cp.setGoki(resData.getGoki());
    //
    //                // 対応装置種別CD
    //                cp.setTaiouSotiSbtCd(resData.getTaiouSotisbtCd());
    //
    //                // 情報種別Cd
    //                cp.setJohosbtCd(resData.getJohosbtCd());
    //
    //                // 起動モード
    //                cp.setFdcKidoFlg(TroubleCardListCP.FDC_KIDO_FLG_UPD);
    //
    //                // 故障カード一覧画面へ遷移します。
    //                try {
    //                    if (MHH.isDebug()) {
    //                        MHH.debug("[対応情報詳細画面]⇒[故障カード一覧画面]: " + cp);
    //                    }
    //                    frame.setVisible(true);
    //                    frame.receiveParameter(pframe, cp);
    //                } catch (Exception ex) {
    //                    writeErrorLog(ex);
    //                    frame.setVisible(false);
    //                    frame.dispose();
    //                }
    //            }
    //        });
    //    }
    //    return fDCMenuItem;
    //}

    /**
     * <p>[概 要] 対応完了のメニューアイテムを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応完了のメニューアイテム
     */
    private BaseMenuItem getTaiouOverMenuItem() {
        if (taiouOverMenuItem == null) {
            taiouOverMenuItem = new BaseMenuItem();
            taiouOverMenuItem.setText("対応完了");
            taiouOverMenuItem.setSize(110, 25);
            final AbstractFrame pframe = this;
            taiouOverMenuItem.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {

                    // 激甚フラグチェック
                    if (isGekijin(paramCP.getOpcSbtCd())) {
                        return;
                    }

                    SupportEndCP cp = new SupportEndCP();
                    ClientCommonInfo ci = ClientCommonInfo.getInstance();

                    // 個人ユーザとして識別されているかどうかを判定
                    if (ci.isPersonalized()) {
                        cp.setTaiouEndKnm(ci.getCompanyNm());
                        cp.setTaiouEndBnm(ci.getBusyoNm());
                        cp.setTaiouEndNm(ci.getPersonalUserName());
                    } else {
                        // キャッシュエリアより対応完了者情報を取得
                        CacheObject co = CacheObject.getInstance();

                        cp = (SupportEndCP) co.getAttribute(TAIOU_END_BO);
                        if (cp == null) {
                            cp = new SupportEndCP();
                        }
                    }

                    InputSupportEndInfoCL frame = new InputSupportEndInfoCL(pframe);
                    frame.receiveParameter(cp);
                    frame.displaySupportEndInfoInput();
                }
            });
        }
        return taiouOverMenuItem;
    }

    /**
     * <p>[概 要] メーカ公開メニューアイテムを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return メーカ公開メニューアイテム
     */
    // IV-V1-2-1 削除開始
//    private BaseMenuItem getMakerOpenMenuItem() {
//        if (makerOpenMenuItem == null) {
//            makerOpenMenuItem = new BaseMenuItem();
//            makerOpenMenuItem.setText("メーカ公開");
//            makerOpenMenuItem.setSize(110, 25);
//            final AbstractFrame pframe = this;
//            makerOpenMenuItem.addActionListener(new ActionListener() {
//                public void actionPerformed(ActionEvent e) {
//                    // 激甚フラグチェック
//                    if (isGekijin(paramCP.getOpcSbtCd())) {
//                        return;
//                    }
//                    MakerOpenSetupListCL frame = new MakerOpenSetupListCL();
//                    MakerOpenSetupListCP cp = new MakerOpenSetupListCP();
//                    // 東西OPC識別CD
//                    cp.setOpcSbtCd(resData.getOpssbtCd());
//
//                    // ブロック支店CD
//                    cp.setSitenCd(resData.getSitenCd());
//
//                    // エリア
//                    cp.setArea(resData.getSitenNm());
//
//                    // 県域支店CD
//                    cp.setEigyoCd(resData.getEigyoCd());
//
//                    // 県域
//                    cp.setKeniki(resData.getEigyoNm());
//
//                    // サービスセンタCD
//                    cp.setScCd(resData.getScCd());
//
//                    // サービスセンタ
//                    cp.setSc(resData.getScNm());
//
//                    // ビルID
//                    cp.setBillId(resData.getBillId());
//
//                    // ビル
//                    //CWK2-0019PT2 修正開始
//                    //cp.setBill(resData.getBillTaNm());
//                    cp.setBill(StringUtil.ltrim(resData.getBlrankNm() + resData.getBillTaNm()));
//                    //CWK2-0019PT2 修正終了
//
//                    // フロアCD
//                    cp.setFloorCd(resData.getFloorCd());
//
//                    // フロア
//                    cp.setFloor(resData.getFloorTaNm());
//
//                    // 監視設備ＩＤ
//                    cp.setKanshiSetubiId(resData.getSotiId());
//
//                    // 設備
//                    String setubi1 = StringUtil.toEmptyString(resData.getTaiouSotNm());
//                    String setubi2 = StringUtil.toEmptyString(resData.getSotNm2());
//                    cp.setSetubi(setubi1 + " " + setubi2);
//
//                    // 号器
//                    cp.setGoki(resData.getGoki());
//
//                    // 対応基本ID
//                    cp.setTaiouId(resData.getTaiouId());
//
//                    // 対応基本番号
//                    cp.setTaiouNo(resData.getTaiouNo());
//
//                    // 対応装置種別CD
//                    cp.setTaiouSotiSbtCd(resData.getTaiouSotisbtCd());
//
//                    // 起動モード
//                    cp.setKidoMode(MakerOpenSetupListCP.KIDO_FLG_UPD);
//
//                    // メーカ公開画面へ遷移します。
//                    try {
//                        if (MHH.isDebug()) {
//                            MHH.debug("[対応情報詳細画面]⇒[メーカ公開画面]: " + cp);
//                        }
//                        frame.setVisible(true);
//                        frame.receiveParameter(pframe, cp);
//                    } catch (Exception ex) {
//                        writeErrorLog(ex);
//                        frame.setVisible(false);
//                        frame.dispose();
//                    }
//                }
//            });
//        }
//        return makerOpenMenuItem;
//    }
    // IV-V1-2-1 削除終了

    /**
     * <p>[概 要] 履歴追加(手入力)メニューアイテムを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 履歴追加(手入力)メニューアイテム
     */
    private BaseMenuItem getHistoryhandIntoMenuItem() {
        if (historyhandIntoMenuItem == null) {
            historyhandIntoMenuItem = new BaseMenuItem();
            historyhandIntoMenuItem.setText("履歴追加(手入力)");
            historyhandIntoMenuItem.setSize(110, 25);
            final AbstractFrame thisFrame = this;
            historyhandIntoMenuItem.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    // 激甚フラグチェック
                    if (isGekijin(paramCP.getOpcSbtCd())) {
                        return;
                    }
                    // CWK2-0015 FC 追加開始
//                    SupportHistoryEntryCL cl = new SupportHistoryEntryCL();
//                    // 画面間パラメータを取得します。
//                    SupportEntryCP cp = getSupportHistoryEntryCP();
//                    // 履歴登録画面へ遷移します。
//                    try {
//                        if (MHH.isDebug()) {
//                            MHH.debug("[対応情報詳細画面]⇒[履歴登録画面]: " + cp);
//                        }
//                        cl.setVisible(true);
//                        cl.receiveParameter(thisFrame, cp);
//                    } catch (Exception ex) {
//                        writeErrorLog(ex);
//                        cl.setVisible(false);
//                        cl.dispose();
//                    }
                    // F010700 「対応履歴登録」画面が表示されているか確認。
                    String taiouNo = text1.getText();
                    // CWK2-0075 PT2 追加開始
                    //String[] msgId = SupportHistoryEntryCL.getAlarmMessageId();
                    String[] msgId = SupportHistoryEntryCL.getAlarmMessageId(taiouNo);
                    // CWK2-0075 PT2 追加終了
                    if (msgId[0].length() > 0) {
                        SimpleDateFormat sdf = new SimpleDateFormat("MM'/'dd' 'HH':'mm");
                        BaseDialog dialog = BaseDialog.createDialog(thisFrame,
                                thisFrame.getTitle(),
                                sdf.format(new Date()),
                                DialogConstants.BUTTON_KIND_OK,
                                DialogConstants.MESSAGE_KIND_WARNING,
                                msgId[0]);
                        dialog.showDialog();
                    } else {
                        // CWK2-0075 PT2 追加開始
                        // SupportHistoryEntryCL cl = SupportHistoryEntryCL.getInstance();
                        SupportHistoryEntryCL cl = SupportHistoryEntryCL.getInstance(taiouNo);
                        // CWK2-0075 PT2 追加終了
                        // 画面間パラメータを取得します。
                        SupportEntryCP cp = getSupportHistoryEntryCP();
                        // 履歴登録画面へ遷移します。
                        try {
                            if (MHH.isDebug()) {
                                MHH.debug("[対応情報詳細画面]⇒[履歴登録画面]: " + cp);
                            }
                            cl.setVisible(true);
                            cl.receiveParameter(thisFrame, cp);
                        } catch (Exception ex) {
                            writeErrorLog(ex);
                            cl.setVisible(false);
                            cl.dispose();
                        }
                    }
                    // CWK2-0015 FC 追加終了
                }
            });
        }
        return historyhandIntoMenuItem;
    }

    /**
     * <p>[概 要] 履歴追加(イベント)メニューアイテムを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 履歴追加(イベント)メニューアイテム
     */
    private BaseMenuItem getHistoryEventAddMenuItem() {
        if (historyEventAddMenuItem == null) {
            historyEventAddMenuItem = new BaseMenuItem();
            historyEventAddMenuItem.setText("履歴追加(イベント)");
            historyEventAddMenuItem.setSize(110, 25);
            historyEventAddMenuItem.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    // 激甚フラグチェック
                    if (isGekijin(paramCP.getOpcSbtCd())) {
                        return;
                    }
                    EventHistorySrchCP cp = getEventHistorySrchCP();
                    // 画面フラグ
                    cp.setGamenFlg(EventHistorySrchCP.FROM_SUPPORT_HISTORY);

                    // イベント履歴検索条件設定画面へ遷移します。
                    try {
                        if (MHH.isDebug()) {
                            MHH.debug("[対応情報詳細画面]⇒[イベント履歴検索条件設定画面]: " + cp);
                        }
                        doDisplayEventHistoryCL(cp);
                    } catch (Exception ex) {
                        writeErrorLog(ex);
                    }
                }
            });
        }
        return historyEventAddMenuItem;
    }

    /**
     * <p>[概 要] イベント履歴検索設定画面を起動します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param param 画面間遷移パラメータ
     */
    private void doDisplayEventHistoryCL(EventHistorySrchCP param) {
        final AbstractFrame thisFrame = this;
        String[] msgId = EventHistorySrchCL.getAlarmMessageId(param.getGamenFlg());
        if (msgId[0].length() > 0) {
            SimpleDateFormat sdf = new SimpleDateFormat("MM'/'dd' 'HH':'mm");
            BaseDialog alarmDialog = BaseDialog.createDialog(this, FUNCTION_NAME, sdf
                    .format(new Date()), DialogConstants.BUTTON_KIND_OK,
                    DialogConstants.MESSAGE_KIND_WARNING, msgId[0], new String[]{msgId[1]});

            // ダイアログを表示します。
            alarmDialog.showDialog();
        } else {
            if (!EventHistorySrchCL.isExistInstance()) {
                EventHistorySrchCL cl = EventHistorySrchCL.getInstance();
                cl.receiveParameter(thisFrame, param);
                cl.setVisible(true);
            } else {
                EventHistorySrchCL cl = EventHistorySrchCL.getInstance();
                cl.setVisible(true);
            }
        }
    }

    /**
     * <p>[概 要] 履歴変更メニューアイテムを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 履歴変更メニューアイテム
     */
    private BaseMenuItem getHistoryChgMenuItem() {
        if (historyChgMenuItem == null) {
            historyChgMenuItem = new BaseMenuItem();
            historyChgMenuItem.setText("履歴変更");
            historyChgMenuItem.setSize(110, 25);
            historyChgMenuItem.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    // 激甚フラグチェック
                    if (isGekijin(paramCP.getOpcSbtCd())) {
                        return;
                    }
                    doHistoryChg();
                }
            });
        }
        return historyChgMenuItem;
    }

    /**
     * <p>[概 要] 履歴変更を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void doHistoryChg() {
        boolean[] idx = getSelectedIndex();
        for (int i = 0; i < idx.length; i++) {
            if (idx[i]) {
                // CWK2-0075 PT2 追加開始
                String taiouNo = text1.getText();
                String[] msgId = SupportHistoryChgCL.getAlarmMessageId(taiouNo);
                if (msgId[0].length() > 0) {
                    SimpleDateFormat sdf = new SimpleDateFormat("MM'/'dd' 'HH':'mm");
                    BaseDialog dialog = BaseDialog.createDialog(this,
                            this.getTitle(),
                            sdf.format(new Date()),
                            DialogConstants.BUTTON_KIND_OK,
                            DialogConstants.MESSAGE_KIND_WARNING,
                            msgId[0]);
                    dialog.showDialog();
                } else {
                    SupportHistoryChgCL cl = SupportHistoryChgCL.getInstance(taiouNo);
                    // 画面間パラメータを取得します。
                    SupportHistoryOutputBO historyBO = (SupportHistoryOutputBO) historyList.get(i);
                    SupportEntryCP cp = getSupportHistoryChgCP(historyBO);
                    // 履歴変更画面へ遷移します。
                    try {
                        if (MHH.isDebug()) {
                            MHH.debug("[対応情報詳細画面]⇒[履歴変更画面]: " + cp);
                        }
                        cl.setVisible(true);
                        cl.receiveParameter(this, cp);
                    } catch (Exception ex) {
                        writeErrorLog(ex);
                        cl.setVisible(false);
                        cl.dispose();
                    }
                }

//                SupportHistoryChgCL cl = new SupportHistoryChgCL();
//                // 画面間パラメータを取得します。
//                SupportHistoryOutputBO historyBO = (SupportHistoryOutputBO) historyList.get(i);
//                SupportEntryCP cp = getSupportHistoryChgCP(historyBO);
//                // 履歴変更画面へ遷移します。
//                try {
//                    if (MHH.isDebug()) {
//                        MHH.debug("[対応情報詳細画面]⇒[履歴変更画面]: " + cp);
//                    }
//                    cl.setVisible(true);
//                    cl.receiveParameter(this, cp);
//                } catch (Exception ex) {
//                    writeErrorLog(ex);
//                    cl.setVisible(false);
//                    cl.dispose();
//                }
                // CWK2-0075 PT2 追加終了
            }
        }
    }

    /**
     * <p>[概 要] 履歴削除メニューアイテムを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 履歴削除メニューアイテム
     */
    private BaseMenuItem getHistoryDelMenuItem() {
        if (historyDelMenuItem == null) {
            historyDelMenuItem = new BaseMenuItem();
            historyDelMenuItem.setText("履歴削除");
            historyDelMenuItem.setSize(110, 25);
            historyDelMenuItem.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    // 激甚フラグチェック
                    if (isGekijin(paramCP.getOpcSbtCd())) {
                        return;
                    }
                    // CWK2-0067SP 追加開始
                    if (!checkUpperLimitValue()) {
                        showLimitErrorDialog();
                        return;
                    }
                    // CWK2-0067SP 追加終了
                    conFirmHistoryDel();
                }
            });
        }
        return historyDelMenuItem;
    }

    /**
     * <p>[概 要] 関連ファイルメニューアイテムを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 関連ファイルメニューアイテム
     */
    private BaseMenuItem getRelatedFileMenuItem() {
        if (relatedFileMenuItem == null) {
            relatedFileMenuItem = new BaseMenuItem();
            relatedFileMenuItem.setText("関連ファイル");
            relatedFileMenuItem.setSize(110, 25);
            final AbstractFrame thisFrame = this;
            relatedFileMenuItem.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    // 激甚フラグチェック
                    if (isGekijin(paramCP.getOpcSbtCd())) {
                        return;
                    }
                    RelatedFileCL cl = new RelatedFileCL();
                    RelatedFileCP cp = getRelatedFileCP();

                    // 関連ファイル画面へ遷移します。
                    try {
                        if (MHH.isDebug()) {
                            MHH.debug("[対応情報詳細画面]⇒[関連ファイル画面]: " + cp);
                        }
                        cl.setVisible(true);
                        cl.receiveParameter(thisFrame, cp);
                    } catch (Exception ex) {
                        writeErrorLog(ex);
                        cl.setVisible(false);
                        cl.dispose();
                    }
                }
            });
        }
        return relatedFileMenuItem;
    }

    /**
     * <p>[概 要] ＳＣ再引継ぎメニューアイテムを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] v2_2-50追加。</p>
     * @return ＳＣ再引継ぎメニューアイテム
     */
    protected BaseMenuItem getSCHikitsugiMenuItem() {
        if (scHikitsugiMenuItem == null) {
            scHikitsugiMenuItem = new BaseMenuItem();
            scHikitsugiMenuItem.setText("ＳＣ再引継ぎ");
            final AbstractFrame thisFrame = this;
            scHikitsugiMenuItem.addActionListener(new java.awt.event.ActionListener() {
                public void actionPerformed(java.awt.event.ActionEvent e) {
                    // 激甚フラグチェック
                    if (isGekijin(paramCP.getOpcSbtCd())) {
                        return;
                    }
                    BaseDialog dialogSc = BaseDialog.createDialog(thisFrame,
                            thisFrame.getTitle(),
                            null,
                            DialogConstants.BUTTON_KIND_OKCANCEL,
                            DialogConstants.MESSAGE_KIND_QUESTION,
                            MESSAGE_ID_SCSAIHIKITSUGI);
                    dialogKind = DIALOG_KIND_SCHIKITSUGI;
                    //ダイアログを表示します。
                    dialogSc.showDialog();
                }
            });
        }
        return scHikitsugiMenuItem;
    }

    /**
     * <p>[概 要] 情報ポップアップメニューを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 情報ポップアップメニュー
     */
    private BasePopupMenu getjyouhouPopupMenu() {
        if (jyouhouPopupMenu == null) {
            jyouhouPopupMenu = new BasePopupMenu();
            jyouhouPopupMenu.add(getTkskEquipmentMenuItem());
            jyouhouPopupMenu.add(getTkskBilMenuItem());
            jyouhouPopupMenu.add(getTkskCKDCMenuItem());
            jyouhouPopupMenu.add(getTkskENGMenuItem());
            jyouhouPopupMenu.add(getEventHistoryMenuItem());
            jyouhouPopupMenu.add(getrunjyoutaiMenuItem());
            jyouhouPopupMenu.add(getMapinfoMenuItem());
            jyouhouPopupMenu.add(getBilinfoMenuItem());
            jyouhouPopupMenu.add(getEquipmentinfoMenuItem());
            // III-V1-5-10 削除行
            //jyouhouPopupMenu.add(getSagyouPlaninfoMenuItem());
            // IV-V1-2-1 削除行
            //jyouhouPopupMenu.add(getSyuuchiRennrakuMenuItem());
            jyouhouPopupMenu.add(getpCadMenuItem());
            jyouhouPopupMenu.add(getSdMachineinfoMenuItem());
            jyouhouPopupMenu.add(getWarnningMaskListMenuItem());
            jyouhouPopupMenu.add(getNewsErrorsyousaiMenuItem());
            jyouhouPopupMenu.add(getTeidenninfoMenuItem());
            jyouhouPopupMenu.add(geteNGinfoMenuItem());
            jyouhouPopupMenu.add(getbMachineinfoMenuItem());
            jyouhouPopupMenu.add(getMacroWarnninginfoMenuItem());
            jyouhouPopupMenu.add(getKeisokuinfoMenuItem());
            jyouhouPopupMenu.add(getinfoMenuItem());
            // v4-3-2追加行
            jyouhouPopupMenu.add(getTrblsupportMenuItem());
            jyouhouPopupMenu.addPopupMenuListener(new PopupMenuListener() {

                public void popupMenuWillBecomeVisible(PopupMenuEvent e) {
                    menuCount++;
                }

                public void popupMenuWillBecomeInvisible(PopupMenuEvent e) {
                    menuCount--;
                }

                public void popupMenuCanceled(PopupMenuEvent e) {
                }
            });
        }
        return jyouhouPopupMenu;
    }

    /**
     * <p>[概 要] 定間隔計測(設備)メニューアイテムを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 定間隔計測(設備)メニューアイテム
     */
    private BaseMenuItem getTkskEquipmentMenuItem() {
        if (tkskEquipmentMenuItem == null) {
            tkskEquipmentMenuItem = new BaseMenuItem();
            tkskEquipmentMenuItem.setText("定間隔計測(設備)");
            tkskEquipmentMenuItem.setSize(110, 25);
            tkskEquipmentMenuItem.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    // ０件対応
                    int cnt = getSelectedCount();
                    if (cnt == 0) {
                        RegIntMeasDispCP cp = getRegIntMeasDispCPByBasic();
                        cp.setType(RegIntMeasDispCP.TYPE_EQUIP);
                        //CWK2-0192PT 追加開始
                        if (MHH.isDebug()) {
                            MHH.debug("[対応情報詳細画面]⇒[定間隔計測（設備）基本]: " + cp);
                        }
                        //CWK2-0192PT 追加終了
                        showRegIntMeasDisp(cp);
                    } else {
                        // 複数件対応
                        boolean[] idx = getSelectedIndex();
                        for (int i = 0; i < idx.length; i++) {
                            if (idx[i]) {
                                SupportHistoryOutputBO historyBO
                                        = (SupportHistoryOutputBO) historyList.get(i);
                                RegIntMeasDispCP cp = getRegIntMeasDispCP(historyBO);
                                cp.setType(RegIntMeasDispCP.TYPE_EQUIP);
                                //CWK2-0192PT 追加開始
                                if (MHH.isDebug()) {
                                    MHH.debug("[対応情報詳細画面]⇒[定間隔計測（設備）履歴]: " + cp);
                                }
                                //CWK2-0192PT 追加終了
                                showRegIntMeasDisp(cp);
                            }
                        }
                    }
                }
            });
        }
        return tkskEquipmentMenuItem;
    }

    /**
     * <p>[概 要] 定間隔計測(ビル)メニューアイテムを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 定間隔計測(ビル)メニューアイテム
     */
    private BaseMenuItem getTkskBilMenuItem() {
        if (tkskBilMenuItem == null) {
            tkskBilMenuItem = new BaseMenuItem();
            tkskBilMenuItem.setText("定間隔計測(ビル)");
            tkskBilMenuItem.setSize(110, 25);
            tkskBilMenuItem.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    // ０件対応
                    int cnt = getSelectedCount();
                    if (cnt == 0) {
                        RegIntMeasDispCP cp = getRegIntMeasDispCPByBasic();
                        cp.setType(RegIntMeasDispCP.TYPE_BILL);
                        //CWK2-0192PT 追加開始
                        if (MHH.isDebug()) {
                            MHH.debug("[対応情報詳細画面]⇒[定間隔計測（ビル）基本]: " + cp);
                        }
                        //CWK2-0192PT 追加終了
                        showRegIntMeasDisp(cp);
                    } else {
                        // 複数件対応
                        boolean[] idx = getSelectedIndex();
                        for (int i = 0; i < idx.length; i++) {
                            if (idx[i]) {
                                SupportHistoryOutputBO historyBO
                                        = (SupportHistoryOutputBO) historyList.get(i);
                                RegIntMeasDispCP cp = getRegIntMeasDispCP(historyBO);
                                cp.setType(RegIntMeasDispCP.TYPE_BILL);
                                //CWK2-0192PT 追加開始
                                if (MHH.isDebug()) {
                                    MHH.debug("[対応情報詳細画面]⇒[定間隔計測（ビル）履歴]: " + cp);
                                }
                                //CWK2-0192PT 追加終了
                                showRegIntMeasDisp(cp);
                            }
                        }
                    }
                }
            });
        }
        return tkskBilMenuItem;
    }

    /**
     * <p>[概 要] 定間隔計測（蓄電池）メニューアイテムを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 定間隔計測（蓄電池）メニューアイテム
     */
    private BaseMenuItem getTkskCKDCMenuItem() {
        if (tkskCKDCMenuItem == null) {
            tkskCKDCMenuItem = new BaseMenuItem();
            tkskCKDCMenuItem.setText("定間隔計測(蓄電池)");
            tkskCKDCMenuItem.setSize(110, 25);
            tkskCKDCMenuItem.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    // ０件対応
                    int cnt = getSelectedCount();
                    if (cnt == 0) {
                        RegIntMeasDispCP cp = getRegIntMeasDispCPByBasic();
                        cp.setType(RegIntMeasDispCP.TYPE_BAT);
                        //CWK2-0192PT 追加開始
                        if (MHH.isDebug()) {
                            MHH.debug("[対応情報詳細画面]⇒[定間隔計測（蓄電池）基本]: " + cp);
                        }
                        //CWK2-0192PT 追加終了
                        showRegIntMeasDisp(cp);
                    } else {
                        // 複数件対応
                        boolean[] idx = getSelectedIndex();
                        for (int i = 0; i < idx.length; i++) {
                            if (idx[i]) {
                                SupportHistoryOutputBO historyBO
                                        = (SupportHistoryOutputBO) historyList.get(i);
                                RegIntMeasDispCP cp = getRegIntMeasDispCP(historyBO);
                                cp.setType(RegIntMeasDispCP.TYPE_BAT);
                                //CWK2-0192PT 追加開始
                                if (MHH.isDebug()) {
                                    MHH.debug("[対応情報詳細画面]⇒[定間隔計測（蓄電池）履歴]: " + cp);
                                }
                                //CWK2-0192PT 追加終了
                                showRegIntMeasDisp(cp);
                            }
                        }
                    }
                }
            });
        }
        return tkskCKDCMenuItem;
    }

    /**
     * <p>[概 要] 定間隔計測（ＥＮＧ）メニューアイテムを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 定間隔計測（ＥＮＧ）メニューアイテム
     */
    private BaseMenuItem getTkskENGMenuItem() {
        if (tkskENGMenuItem == null) {
            tkskENGMenuItem = new BaseMenuItem();
            tkskENGMenuItem.setText("定間隔計測(ＥＮＧ)");
            tkskENGMenuItem.setSize(110, 25);
            tkskENGMenuItem.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    // ０件対応
                    int cnt = getSelectedCount();
                    if (cnt == 0) {
                        RegIntMeasDispCP cp = getRegIntMeasDispCPByBasic();
                        cp.setType(RegIntMeasDispCP.TYPE_ENG);
                        //CWK2-0192PT 追加開始
                        if (MHH.isDebug()) {
                            MHH.debug("[対応情報詳細画面]⇒[定間隔計測（ＥＮＧ）基本]: " + cp);
                        }
                        //CWK2-0192PT 追加終了
                        showRegIntMeasDisp(cp);
                    } else {
                        // 複数件対応
                        boolean[] idx = getSelectedIndex();
                        for (int i = 0; i < idx.length; i++) {
                            if (idx[i]) {
                                SupportHistoryOutputBO historyBO
                                        = (SupportHistoryOutputBO) historyList.get(i);
                                RegIntMeasDispCP cp = getRegIntMeasDispCP(historyBO);
                                cp.setType(RegIntMeasDispCP.TYPE_ENG);
                                //CWK2-0192PT 追加開始
                                if (MHH.isDebug()) {
                                    MHH.debug("[対応情報詳細画面]⇒[定間隔計測（ＥＮＧ）履歴]: " + cp);
                                }
                                //CWK2-0192PT 追加終了
                                showRegIntMeasDisp(cp);
                            }
                        }
                    }
                }
            });
        }
        return tkskENGMenuItem;
    }

    /**
     * <p>[概 要] イベント履歴メニューアイテムを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return イベント履歴メニューアイテム
     */
    private BaseMenuItem getEventHistoryMenuItem() {
        if (eventHistoryMenuItem == null) {
            eventHistoryMenuItem = new BaseMenuItem();
            eventHistoryMenuItem.setText("イベント履歴");
            eventHistoryMenuItem.setSize(110, 25);
            eventHistoryMenuItem.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    EventHistorySrchCP cp = getEventHistorySrchCP();
                    // 画面フラグ
                    cp.setGamenFlg(EventHistorySrchCP.FROM_OTHERS);

                    // イベント履歴検索条件設定画面へ遷移します。
                    try {
                        if (MHH.isDebug()) {
                            MHH.debug("[対応情報詳細画面]⇒[イベント履歴検索条件設定画面]: " + cp);
                        }
                        doDisplayEventHistoryCL(cp);
                    } catch (Exception ex) {
                        writeErrorLog(ex);
                    }
                }
            });
        }
        return eventHistoryMenuItem;
    }

    /**
     * <p>[概 要] サポートメニューアイテムを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2009/08/19 v4-3-2 追加</p>
     * @return 代替ユニット検索メニューアイテム
     */
    protected BaseMenuItem getTrblsupportMenuItem() {

        if (trblSupportMenuItem == null) {
            trblSupportMenuItem = new BaseMenuItem();
            // IV-V1-2-1 変更行
            //trblSupportMenuItem.setText("故障対応サポート");
            trblSupportMenuItem.setText("代替ユニット検索");

            // 代替ユニット検索メニューアイテム押下時に処理を実行。(IV-V1-2-1 故障対応サポート→代替ユニット)
            trblSupportMenuItem.addActionListener(new java.awt.event.ActionListener() {
                public void actionPerformed(java.awt.event.ActionEvent e) {

                    // 代替ユニットパラメータを取得。(IV-V1-2-1 故障対応サポート→代替ユニット)
                    ITrblSupportCP itrblSupportCP = getTrblSupportCP();
                    //例外及びエラー発生時の通知対象を設定。
                    IExternalSystemUrlCallBack callBack = itrblSupportCP
                                    .getExternalSystemUrlCallBack();

                        if (MHH.isDebug()) {
                            // IV-V1-2-1 変更行
                            //MHH.debug("保守支援Web・故障対応サポート起動要求処理開始（他システム連携機能 Ｗｅｂ起動処理）");
                            MHH.debug("保守支援Web・代替ユニット検索サポート起動要求処理開始（他システム連携機能 Ｗｅｂ起動処理）");
                            MHH.debug("引継ぎ情報：監視装置ＩＤ（必須）は" + itrblSupportCP.getSotiId() + "です。");
                            // IV-V1-2-1 削除行
                            //MHH.debug("引継ぎ情報：警報ＩＤ（任意）は" + itrblSupportCP.getKeihoId() + "です。");
                            MHH.debug("引継ぎ情報：東西ＯＰＣ識別ＣＤ（必須）は" + itrblSupportCP.getOpssbtCd() + "です。");
                        }
                        try {
                            int code = SsoBrowserLauncher.launchTrblSupport(
                                    itrblSupportCP.getSotiId(),
                                    // IV-V1-2-1 変更行
                                    //itrblSupportCP.getKeihoId(),
                                    NullValueConstants.LONG_NULL,
                                    itrblSupportCP.getOpssbtCd());
                            if (callBack != null) {
                                // 返却されたコードを通知
                                callBack
                                    .callBackExternalSystemUrlCode(code);
                            }
                        } catch (Exception x) {
                            if (callBack != null) {
                                // 例外を通知
                                callBack
                                    .callBackExternalSystemUrlException(x);
                            }
                        }
                        if (MHH.isDebug()) {
                            // IV-V1-2-1 変更行
                            //MHH.debug("保守支援Web・故障対応サポート起動要求処理終了（他システム連携機能 Ｗｅｂ起動処理）");
                            MHH.debug("保守支援Web・代替ユニット検索サポート起動要求処理終了（他システム連携機能 Ｗｅｂ起動処理）");
                        }
                }
            });
        }
        return trblSupportMenuItem;
    }

    /**
     * <p>[概 要] 保守支援Web・代替ユニット検索パラメータを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2009/08/19 v4-3-2 追加</p>
     * @return 保守支援Web・代替ユニット検索引継ぎパラメータ
     */
    private ITrblSupportCP getTrblSupportCP() {

        TrblSupportCP trblSupportCP = new TrblSupportCP();

        // 結果の呼び戻しを設定
        trblSupportCP.setExternalSystemUrlCallBack(this);
        // 表示中の対応基本情報を取得し、代替手配ユニットのパラメータに設定。(IV-V1-2-1 故障対応サポート→代替手配ユニット)
        // 対応基本情報に紐付く監視装置ＩＤ
        trblSupportCP.setSotiId(resData.getSotiId());
        // 対応基本情報に紐付く警報ＩＤ
        // IV-V1-2-1 削除行
        //trblSupportCP.setKeihoId(resData.getKeihoId());
        // 対応基本情報に紐付く東西ＯＰＣ識別ＣＤ
        trblSupportCP.setOpssbtCd(resData.getOpssbtCd());

        return trblSupportCP;
    }

    /**
     * <p>[概 要] 運転状態メニューアイテムを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 運転状態メニューアイテム
     */
    private BaseMenuItem getrunjyoutaiMenuItem() {
        if (runjyoutaiMenuItem == null) {
            runjyoutaiMenuItem = new BaseMenuItem();
            runjyoutaiMenuItem.setText("運転状態");
            runjyoutaiMenuItem.setSize(110, 25);
            runjyoutaiMenuItem.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {

                    // 運転状態情報を取得します。
                    SupportHistoryOutputBO historyBO
                            = (SupportHistoryOutputBO) historyList.get(getSelectedRowIndex());
                    List runStatusList;
                    int cnt = getSelectedCount();
                    // 選択なしの場合
                    if (cnt == 0) {
                        runStatusList = getRunStatusInfoList(resBO.getRunStatusMap(), resData.getSotiId());
                    } else {
                        runStatusList = getRunStatusInfoList(resBO.getRunStatusMap(), historyBO.getSotiId());
                    }
                    if (runStatusList == null || runStatusList.size() <= 0) {
                        return;
                    }
                    //CWK2-0030PT3 修正開始
                    //OpeStatInfoDispCL frame = new OpeStatInfoDispCL();
                    boolean frameFlg = false;
                    //CWK2-0030PT3 修正終了
                    OpeStatInfoCP cp = new OpeStatInfoCP();
                    // 東西OPC識別CD
                    //CWK2-0030PT3 修正開始
                    //cp.setOpcSbtCd(historyBO.getOpssbtCd());
                    cp.setOpcSbtCd(resData.getOpssbtCd());
                    //CWK2-0030PT3 修正終了

                    // 運転状態情報を取得します。
                    SupportRunStatusBO runStatusBo = (SupportRunStatusBO) runStatusList.get(0);
                    int sotiIfCd = runStatusBo.getSotiIfCd();
                    if (sotiIfCd == SotiIfCdConstants.SNMP) {
                        // ブロックCD
                        cp.setSitenCd(runStatusBo.getSitenCd());
                        // 県域CD
                        cp.setEigyoCd(runStatusBo.getEigyoCd());
                        // サービスセンタCD
                        cp.setScCd(runStatusBo.getScCd());
                        // ビルID
                        cp.setBillId(runStatusBo.getBillId());
                        // 監視装置ID
                        cp.setSotiId(runStatusBo.getSotiId());
                        // 運転状態情報項目名称
                        cp.setSknkomokuNm("全項目");
                        // 処理番号
                        cp.setShoriNo("00");
                    } else {
                        // ブロックCD
                        cp.setSitenCd(runStatusBo.getSitenCd());
                        // 県域CD
                        cp.setEigyoCd(runStatusBo.getEigyoCd());
                        // サービスセンタCD
                        cp.setScCd(runStatusBo.getScCd());
                        // ビルID
                        cp.setBillId(runStatusBo.getBillId());
                        // 監視装置ID
                        cp.setSotiId(runStatusBo.getSotiId());

                        // 運転状態情報の件数を取得します。
                        int count = runStatusList.size();
                        if (count == 1) {
                            // 運転状態情報項目名称
                            cp.setSknkomokuNm(runStatusBo.getSknkomokuNm());
                            // 処理番号
                            cp.setShoriNo(runStatusBo.getShoriNo());
                        //CWK2-0030PT3 追加開始
                        } else if (count > 1) {
                            frameFlg = true;
                        //CWK2-0030PT3 追加終了
                        } else {
                            // 運転状態情報項目名称
                            cp.setSknkomokuNm(null);
                            // 処理番号
                            cp.setShoriNo(null);
                        }
                    }

                    //CWK2-0030PT3 追加開始
                    OpeStatInfoDispCL frame = null;
                    OpeStatInfoSetupCL frame2 = null;
                    //CWK2-0030PT3 追加終了
                    // 運転状態画面へ遷移します。
                    try {
                        if (MHH.isDebug()) {
                            MHH.debug("[対応情報詳細画面]⇒[運転状態画面]: " + cp);
                        }
                        //CWK2-0030PT3 修正開始
                        //frame.setVisible(true);
                        //frame.receiveParentParameter(cp);
                        //frame.displayOpeStatInfoDisp();
                        if (!frameFlg) {
                            frame = new OpeStatInfoDispCL();

                            frame.setVisible(true);
                            frame.receiveParentParameter(cp);
                            frame.displayOpeStatInfoDisp();
                        } else {
                            frame2 = new OpeStatInfoSetupCL();

                            frame2.setVisible(true);
                            frame2.receiveParentParameter(cp);
                            frame2.displayOpeStatInfoSetup();
                        }
                        //CWK2-0030PT3 修正終了
                    } catch (Exception ex) {
                        writeErrorLog(ex);
                        //CWK2-0030PT3 追加開始
                        //frame.setVisible(false);
                        //frame.dispose();
                        if (!frameFlg) {
                            if (frame != null) {
                                frame.setVisible(false);
                                frame.dispose();
                            }
                        } else {
                            if (frame2 != null) {
                                frame2.setVisible(false);
                                frame2.dispose();
                            }
                        }
                        //CWK2-0030PT3 追加終了
                    }
                }
            });
        }
        return runjyoutaiMenuItem;
    }

    /**
     * <p>[概 要] 地図情報メニューアイテムを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 地図情報メニューアイテム
     */
    private BaseMenuItem getMapinfoMenuItem() {

        if (mapinfoMenuItem == null) {

            mapinfoMenuItem = new BaseMenuItem();
            mapinfoMenuItem.setText("地図情報");
            mapinfoMenuItem.setSize(110, 25);
            mapinfoMenuItem.addActionListener(new ActionListener() {

                public void actionPerformed(ActionEvent e) {

                    // II-V1-5-7 変更開始
                    //String billId = resData.getBillId();
                    //// CWK2-0074 SI4 修正行
                    //MapSysUtil.mapSystemDisp(billId);
                    // 地図情報パラメータを取得します。
                    IMapSysCP mapInfoCP = getMapInfoCP();
                    // 例外及びエラー発生時の通知対象を設定します。
                    IExternalSystemUrlCallBack callBack =
                                            mapInfoCP.getExternalSystemUrlCallBack();
                    if (MHH.isDebug()) {
                        MHH.debug("保守支援Web・地図情報表示画面"
                                // IV-V1-2-1 変更開始
                                //+ "（ポータルメニュー以外）起動要求処理開始"
                                + "起動要求処理開始"
                                // IV-V1-2-1 変更終了
                                + "（他システム連携機能 Ｗｅｂ起動処理）");
                        MHH.debug("引継ぎ情報：ビルＩＤは"
                                + mapInfoCP.getBillId() + "です。");
                    }

                    try {
                        int code =
                            SsoBrowserLauncher.launchMapInfo(mapInfoCP.getBillId());
                        if (callBack != null) {
                            // 返却されたコードを通知
                            callBack.callBackExternalSystemUrlCode(code);
                        }
                    } catch (Exception ex) {
                        if (callBack != null) {
                            // 例外を通知
                            callBack.callBackExternalSystemUrlException(ex);
                        }
                    }
                    if (MHH.isDebug()) {
                        MHH.debug("保守支援Web・地図情報表示画面"
                                + "（ポータルメニュー以外）起動要求処理終了"
                                + "（他システム連携機能 Ｗｅｂ起動処理）");
                    }
                    // II-V1-5-7 変更終了
                }
            });
        }
        return mapinfoMenuItem;

    }

    /**
     * <p>[概 要] 地図システム・地図情報受取パラメータを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2012/06/18 II-V1-5-7 追加</p>
     * @return 地図システム・地図情報受取パラメータ
     */
    private IMapSysCP getMapInfoCP() {

        // 地図情報表示システムの受取パラメータを生成
        MapSysCP cp = new MapSysCP();
        cp.setExternalSystemUrlCallBack(this);

        // ビルID
        cp.setBillId(resData.getBillId());

        return cp;
    }

    /**
     * <p>[概 要] ビル情報メニューアイテムを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/12/07 III-V1-5-11 変更</p>
     * @return ビル情報メニューアイテム
     */
    private BaseMenuItem getBilinfoMenuItem() {
        if (bilinfoMenuItem == null) {
            bilinfoMenuItem = new BaseMenuItem();
            bilinfoMenuItem.setText("ビル情報");
            bilinfoMenuItem.setSize(110, 25);
            bilinfoMenuItem.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    String billId = resData.getBillId();
                    int eigyoCd = resData.getEigyoCd();
                    int result = SsoBrowserLauncher.launchBilInfo(billId,
                            eigyoCd);
                    if (result != SSOConst.SSO_MSG_GENERAL_SUCCESS) {
                        // III-V1-5-11 追加開始
                        if (result == SsoBrowserGetOpcSbtCdReplyMsgBO.SERVER_ERROR_CD) {
                            showDialogForServerConnectError();
                        } else if (result == SsoBrowserGetOpcSbtCdReplyMsgBO.OPC_ERROR_CD) {
                            showDialogForGetOpcError();
                        } else if (result == SsoBrowserGetOpcSbtCdReplyMsgBO.SYS_ERROR_CD) {
                            showDialogForSysError();
                        } else {
                        // III-V1-5-11 追加終了
                            showDialogForStartupOtherGamenError(result);
                        // III-V1-5-11 追加行
                        }
                    }
                }
            });
        }
        return bilinfoMenuItem;
    }

    /**
     * <p>[概 要] 設備情報メニューアイテムを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/12/07 III-V1-5-11 変更</p>
     * @return 設備情報メニューアイテム
     */
    private BaseMenuItem getEquipmentinfoMenuItem() {
        if (equipmentinfoMenuItem == null) {
            equipmentinfoMenuItem = new BaseMenuItem();
            equipmentinfoMenuItem.setText("設備情報");
            equipmentinfoMenuItem.setSize(110, 25);
            equipmentinfoMenuItem.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    String billId = resData.getBillId();
                    int eigyoCd = resData.getEigyoCd();
                    String sotiId = resData.getSotiId();
                    int result = SsoBrowserLauncher.launchEquipInfo(billId,
                            eigyoCd,
                            sotiId);
                    if (result != SSOConst.SSO_MSG_GENERAL_SUCCESS) {
                        // III-V1-5-11 追加開始
                        if (result == SsoBrowserGetOpcSbtCdReplyMsgBO.SERVER_ERROR_CD) {
                            showDialogForServerConnectError();
                        } else if (result == SsoBrowserGetOpcSbtCdReplyMsgBO.OPC_ERROR_CD) {
                            showDialogForGetOpcError();
                        } else if (result == SsoBrowserGetOpcSbtCdReplyMsgBO.SYS_ERROR_CD) {
                            showDialogForSysError();
                        } else {
                        // III-V1-5-11 追加終了
                            showDialogForStartupOtherGamenError(result);
                        // III-V1-5-11 追加行
                        }
                    }
                }
            });
        }
        return equipmentinfoMenuItem;
    }

    /**
     * <p>[概 要] 作業計画情報メニューアイテムを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 作業計画情報メニューアイテム
     */
    // IV-V1-2-1 削除開始
//    private BaseMenuItem getSagyouPlaninfoMenuItem() {
//        if (sagyouPlaninfoMenuItem == null) {
//            sagyouPlaninfoMenuItem = new BaseMenuItem();
//            sagyouPlaninfoMenuItem.setText("作業計画情報");
//            sagyouPlaninfoMenuItem.setSize(110, 25);
//            sagyouPlaninfoMenuItem.addActionListener(new ActionListener() {
//                public void actionPerformed(ActionEvent e) {
//                    // ビルID
//                    String billId = resData.getBillId();
//
//                    // 作業日:発生日時
//                    Date date = resData.getHatuDt();
//
//                    int result = SsoBrowserLauncher.launchWorkPlanListDisp(billId,
//                            date);
//                    if (result != SSOConst.SSO_MSG_GENERAL_SUCCESS) {
//                        showDialogForStartupOtherGamenError(result);
//                    }
//                }
//            });
//        }
//        return sagyouPlaninfoMenuItem;
//    }
    // IV-V1-2-1 削除終了
    /**
     * <p>[概 要] 周知連絡メニューアイテムを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/12/07 III-V1-5-11 変更</p>
     * @return 周知連絡メニューアイテム
     */
    // IV-V1-2-1 削除開始
//    private BaseMenuItem getSyuuchiRennrakuMenuItem() {
//        if (syuuchiRennrakuMenuItem == null) {
//            syuuchiRennrakuMenuItem = new BaseMenuItem();
//            syuuchiRennrakuMenuItem.setText("周知連絡");
//            syuuchiRennrakuMenuItem.setSize(110, 25);
//            syuuchiRennrakuMenuItem.addActionListener(new ActionListener() {
//                public void actionPerformed(ActionEvent e) {
//
//                    // 周知規制情報表示区分:「設備」起動
//                    int type = SsoBrowserLauncher.TYPE_URL_COMKNOW_RGLT_INFO_EQUIP;
//
//                    // ビルID
//                    String billId = resData.getBillId();
//
//                    // 県域CD
//                    int eigyoCd = resData.getEigyoCd();
//
//                    //CWK2-0102SI4 修正開始
//                    //// 装置ID
//                    //String sotiId = resData.getSotiId();
//                    // 情報区分が監視対象（Ｂ／Ｌ、業拡）の場合のみ、装置ＩＤをパラメータで引き渡す。
//                    // 装置ID
//                    String sotiId = null;
//                    if (resData.getJohokbnCd() == JohoKbnCdConstants.BL_MONITOR_ON
//                            || resData.getJohokbnCd() == JohoKbnCdConstants.EXBIZ_MONITOR_ON) {
//                        sotiId = resData.getSotiId();
//                    }
//                    //CWK2-0102SI4 修正終了
//
//                    if (resData.getKeihousbtCd() == KeihouSbtCdConstants.POWER_FAILURE) {
//                        // 周知規制情報表示区分:「ビル」起動
//                        type = SsoBrowserLauncher.TYPE_URL_COMKNOW_RGLT_INFO_BILL;
//                    }
//
//                    //CWK2-0102SI4 追加開始
//                    if (MHH.isDebug()) {
//                        MHH.debug("[対応情報詳細画面]⇒[周知連絡]: type=" + type
//                                + ", billId=" + billId
//                                + ", eigyoCd=" + eigyoCd
//                                + ", sotiId=" + sotiId);
//                    }
//                    //CWK2-0102SI4 追加終了
//                    // 起動します
//                    int result = SsoBrowserLauncher.launchComknowRgltInfo(type,
//                            billId,
//                            eigyoCd,
//                            sotiId);
//                    if (result != SSOConst.SSO_MSG_GENERAL_SUCCESS) {
//                        // III-V1-5-11 追加開始
//                        if (result == SsoBrowserGetOpcSbtCdReplyMsgBO.SERVER_ERROR_CD) {
//                            showDialogForServerConnectError();
//                        } else if (result == SsoBrowserGetOpcSbtCdReplyMsgBO.OPC_ERROR_CD) {
//                            showDialogForGetOpcError();
//                        } else if (result == SsoBrowserGetOpcSbtCdReplyMsgBO.SYS_ERROR_CD) {
//                            showDialogForSysError();
//                        } else {
//                        // III-V1-5-11 追加終了
//                            showDialogForStartupOtherGamenError(result);
//                        // III-V1-5-11 追加行
//                        }
//                    }
//                }
//            });
//        }
//        return syuuchiRennrakuMenuItem;
//    }
    // IV-V1-2-1 削除終了
    /**
     * <p>[概 要] 図面管理メニューアイテムを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 図面管理メニューアイテム
     */
    private BaseMenuItem getpCadMenuItem() {
        if (pCadMenuItem == null) {
            pCadMenuItem = new BaseMenuItem();
            // III-V1-5-9 変更行
            //pCadMenuItem.setText("Ｐ－ＣＡＤ");
            // IV-V1-2-1 変更行
            //pCadMenuItem.setText("ＣＡＤ情報表示");
            pCadMenuItem.setText("図面管理");
            pCadMenuItem.setSize(110, 25);
            pCadMenuItem.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    int result = SsoBrowserLauncher.launchCADInfoDisp();
                    if (result != SSOConst.SSO_MSG_GENERAL_SUCCESS) {
                        showDialogForStartupOtherGamenError(result);
                    }
                }
            });
        }
        return pCadMenuItem;
    }

    /**
     * <p>[概 要] 災対機器情報メニューアイテムを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/12/07 III-V1-5-11 変更</p>
     * @return 災対機器情報メニューアイテム
     */
    private BaseMenuItem getSdMachineinfoMenuItem() {
        if (sdMachineinfoMenuItem == null) {
            sdMachineinfoMenuItem = new BaseMenuItem();
            sdMachineinfoMenuItem.setText("災対機器情報");
            sdMachineinfoMenuItem.setSize(110, 25);
            sdMachineinfoMenuItem.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {

                    // ブロック支店まで指定します
                    int result = SsoBrowserLauncher.launchEmergencyMachineList(resData.getSitenCd(),
                            NullValueConstants.INT_NULL,
                            NullValueConstants.INT_NULL,
                            NullValueConstants.INT_NULL,
                            NullValueConstants.INT_NULL,
                            NullValueConstants.INT_NULL);
                    if (result != SSOConst.SSO_MSG_GENERAL_SUCCESS) {
                        // III-V1-5-11 追加開始
                        if (result == SsoBrowserGetOpcSbtCdReplyMsgBO.SERVER_ERROR_CD) {
                            showDialogForServerConnectError();
                        } else if (result == SsoBrowserGetOpcSbtCdReplyMsgBO.OPC_ERROR_CD) {
                            showDialogForGetOpcError();
                        } else if (result == SsoBrowserGetOpcSbtCdReplyMsgBO.SYS_ERROR_CD) {
                            showDialogForSysError();
                        } else {
                        // III-V1-5-11 追加終了
                            showDialogForStartupOtherGamenError(result);
                        // III-V1-5-11 追加行
                        }
                    }
                }
            });
        }
        return sdMachineinfoMenuItem;
    }

    /**
     * <p>[概 要] 警報マスク一覧メニューアイテムを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/12/07 III-V1-5-11 変更</p>
     * @return 警報マスク一覧メニューアイテム
     */
    private BaseMenuItem getWarnningMaskListMenuItem() {
        if (warnningMaskListMenuItem == null) {
            warnningMaskListMenuItem = new BaseMenuItem();
            warnningMaskListMenuItem.setText("警報マスク一覧");
            warnningMaskListMenuItem.setSize(110, 25);
            warnningMaskListMenuItem.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    String billId = resData.getBillId();
                    int eigyoCd = resData.getEigyoCd();
                    // IV-V1-2-1 追加開始
                    int opssbtCd = resData.getOpssbtCd();
                    // IV-V1-2-1 追加終了
                    // IV-V1-2-1 変更開始
                    //int result = SsoBrowserLauncher.launchAlarmMask(billId,
                    //        eigyoCd);
                    int result = SsoBrowserLauncher.launchAlarmMask(billId,
                        eigyoCd, opssbtCd);
                    // IV-V1-2-1 変更終了
                    if (result != SSOConst.SSO_MSG_GENERAL_SUCCESS) {
                        // III-V1-5-11 追加開始
                        if (result == SsoBrowserGetOpcSbtCdReplyMsgBO.SERVER_ERROR_CD) {
                            showDialogForServerConnectError();
                        } else if (result == SsoBrowserGetOpcSbtCdReplyMsgBO.OPC_ERROR_CD) {
                            showDialogForGetOpcError();
                        } else if (result == SsoBrowserGetOpcSbtCdReplyMsgBO.SYS_ERROR_CD) {
                            showDialogForSysError();
                        } else {
                        // III-V1-5-11 追加終了
                            showDialogForStartupOtherGamenError(result);
                        // III-V1-5-11 追加行
                        }
                    }
                }
            });
        }
        return warnningMaskListMenuItem;
    }

    // CWK2-0103 SI4 修正開始
//    /**
//     * <p>[概 要] 通信異常詳細メニューアイテムを返します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @return 通信異常詳細メニューアイテム
//     */
    /**
     * <p>[概 要] 収容情報詳細メニューアイテムを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 収容情報詳細メニューアイテム
     */
    // CWK2-0103 SI4 修正終了
    private BaseMenuItem getNewsErrorsyousaiMenuItem() {
        if (newsErrorsyousaiMenuItem == null) {
            newsErrorsyousaiMenuItem = new BaseMenuItem();
            // CWK2-0103 SI4 修正開始
//            newsErrorsyousaiMenuItem.setText("通信異常詳細");
            newsErrorsyousaiMenuItem.setText("収容情報詳細");
            // CWK2-0103 SI4 修正終了
            newsErrorsyousaiMenuItem.setSize(110, 25);
            newsErrorsyousaiMenuItem.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    AccomInfoDetailCL frame = new AccomInfoDetailCL();
                    AccomInfoDetailCP cp = new AccomInfoDetailCP();
                    // 東西OPC識別CD
                    cp.seteandwOpcDistingCd(resData.getOpssbtCd());
                    // 警報履歴ＩＤ
                    cp.setAlarmId(resData.getKeihoId());
                    int cnt = getSelectedCount();
                    if (cnt == 0) {
                        // ブロックCD
                        cp.setblockBranchCd(resData.getSitenCd());
                        // 県域CD
                        cp.setkenikiBranchCd(resData.getEigyoCd());
                        // サービスセンタCD
                        cp.setscCd(resData.getScCd());
                        // ビルID
                        cp.setbilId(resData.getBillId());
                        // 監視装置ＩＤ
                        cp.setSotiId(resData.getSotiId());
                    } else {
                        SupportHistoryOutputBO historyBO
                            = (SupportHistoryOutputBO) historyList.get(getSelectedRowIndex());

                        // ブロックCD
                        cp.setblockBranchCd(historyBO.getSitenCd());
                        // 県域CD
                        cp.setkenikiBranchCd(historyBO.getEigyoCd());
                        // サービスセンタCD
                        cp.setscCd(historyBO.getScCd());
                        // ビルID
                        cp.setbilId(historyBO.getBillId());
                        // 監視装置ＩＤ
                        cp.setSotiId(historyBO.getSotiId());
                    }

                    // 通信異常詳細画面へ遷移します。
                    try {
                        if (MHH.isDebug()) {
                            // CWK2-0103 SI4 修正開始
//                            MHH.debug("[対応情報詳細画面]⇒[通信異常詳細画面]: " + cp);
                            MHH.debug("[対応情報詳細画面]⇒[収容情報詳細画面]: " + cp);
                            // CWK2-0103 SI4 修正終了
                        }
                        frame.setVisible(true);
                        frame.receiveParentParameter(cp);
                        frame.displayAccomInfoDetail();
                    } catch (Exception ex) {
                        writeErrorLog(ex);
                        frame.setVisible(false);
                        frame.dispose();
                    }

                }
            });
        }
        return newsErrorsyousaiMenuItem;
    }

    /**
     * <p>[概 要] 受電形態情報メニューアイテムを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 受電形態情報メニューアイテム
     */
    private BaseMenuItem getTeidenninfoMenuItem() {
        if (teidenninfoMenuItem == null) {
            teidenninfoMenuItem = new BaseMenuItem();
            //v2_2-05変更行
            //teidenninfoMenuItem.setText("停電情報");
            teidenninfoMenuItem.setText("受電形態情報");
            teidenninfoMenuItem.setSize(110, 25);
            teidenninfoMenuItem.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    PowerfailInfoDispCL frame = new PowerfailInfoDispCL();
                    PowerfailInfoDispCP cp = new PowerfailInfoDispCP();
                    int cnt = getSelectedCount();
                    if (cnt == 0) {
                        // 東西OPC識別CD
                        cp.seteandwOpcDistingCd(resData.getOpssbtCd());
                        // ブロックCD
                        cp.setblockBranchCd(resData.getSitenCd());
                        // 県域CD
                        cp.setkenikiBranchCd(resData.getEigyoCd());
                        // サービスセンタCD
                        cp.setscCd(resData.getScCd());
                        // ビルID
                        cp.setbilId(resData.getBillId());
                    } else {
                        SupportHistoryOutputBO historyBO
                        = (SupportHistoryOutputBO) historyList.get(getSelectedRowIndex());
                        // 東西OPC識別CD
                        cp.seteandwOpcDistingCd(resData.getOpssbtCd());
                        // ブロックCD
                        cp.setblockBranchCd(historyBO.getSitenCd());
                        // 県域CD
                        cp.setkenikiBranchCd(historyBO.getEigyoCd());
                        // サービスセンタCD
                        cp.setscCd(historyBO.getScCd());
                        // ビルID
                        cp.setbilId(historyBO.getBillId());
                    }

                    // 受電形態情報画面へ遷移します。
                    try {
                        if (MHH.isDebug()) {
                            //v2_2-05変更行
                            //MHH.debug("[対応情報詳細画面]⇒[停電情報画面]: " + cp);
                            MHH.debug("[対応情報詳細画面]⇒[受電形態情報表示画面]: " + cp);
                        }
                        frame.setVisible(true);
                        frame.receiveParentParameter(cp);
                        frame.displayPowerfailInfoDisp();
                    } catch (Exception ex) {
                        writeErrorLog(ex);
                        frame.setVisible(false);
                        frame.dispose();
                    }
                }
            });
        }
        return teidenninfoMenuItem;
    }

    /**
     * <p>[概 要] ＥＮＧ情報メニューアイテムを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ＥＮＧ情報メニューアイテム
     */
    private BaseMenuItem geteNGinfoMenuItem() {
        if (eNGinfoMenuItem == null) {
            eNGinfoMenuItem = new BaseMenuItem();
            eNGinfoMenuItem.setText("ＥＮＧ情報");
            eNGinfoMenuItem.setSize(110, 25);
            eNGinfoMenuItem.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    EngManageInfoDispCL frame = new EngManageInfoDispCL();
                    EngManageInfoDispCP cp = new EngManageInfoDispCP();
                    int cnt = getSelectedCount();
                    if (cnt == 0) {
                        // 東西OPC識別CD
                        cp.setA030100eandwOpcDistingCd(resData.getOpssbtCd());
                        // ブロックCD
                        cp.setblockBranchCd(resData.getSitenCd());
                        // 県域CD
                        cp.setkenikiBranchCd(resData.getEigyoCd());
                        // サービスセンタCD
                        cp.setscCd(resData.getScCd());
                        // ビルID
                        cp.setA030100bilId(resData.getBillId());
                    } else {
                        SupportHistoryOutputBO historyBO
                                = (SupportHistoryOutputBO) historyList.get(getSelectedRowIndex());
                        // 東西OPC識別CD
                        cp.setA030100eandwOpcDistingCd(resData.getOpssbtCd());
                        // ブロックCD
                        cp.setblockBranchCd(historyBO.getSitenCd());
                        // 県域CD
                        cp.setkenikiBranchCd(historyBO.getEigyoCd());
                        // サービスセンタCD
                        cp.setscCd(historyBO.getScCd());
                        // ビルID
                        cp.setA030100bilId(historyBO.getBillId());
                    }

                    // ＥＮＧ情報画面へ遷移します。
                    try {
                        if (MHH.isDebug()) {
                            MHH.debug("[対応情報詳細画面]⇒[ＥＮＧ情報画面]: " + cp);
                        }
                        frame.setVisible(true);
                        frame.receiveParentParameter(cp);
                        frame.displayEngManageInfoDisp();
                    } catch (Exception ex) {
                        writeErrorLog(ex);
                        frame.setVisible(false);
                        frame.dispose();
                    }

                }
            });
        }
        return eNGinfoMenuItem;
    }

    /**
     * <p>[概 要] Ｂ系装置情報メニューアイテムを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return Ｂ系装置情報メニューアイテム
     */
    private BaseMenuItem getbMachineinfoMenuItem() {
        if (bMachineinfoMenuItem == null) {
            bMachineinfoMenuItem = new BaseMenuItem();
            bMachineinfoMenuItem.setText("Ｂ系装置情報");
            bMachineinfoMenuItem.setSize(110, 25);
            bMachineinfoMenuItem.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    BkupEquipInfoCL frame = new BkupEquipInfoCL();
                    BkupEquipInfoCP cp = new BkupEquipInfoCP();
                    int cnt = getSelectedCount();
                    if (cnt == 0) {
                        // 東西OPC識別CD
                        cp.setA020900eandwOpcDistingCd(resData.getOpssbtCd());
                        // ブロックCD
                        cp.setblockBranchCd(resData.getSitenCd());
                        // 県域CD
                        cp.setkenikiBranchCd(resData.getEigyoCd());
                        // サービスセンタCD
                        cp.setscCd(resData.getScCd());
                        // ビルID
                        cp.setbilId(resData.getBillId());
                        // 監視装置ＩＤ
                        cp.setA020900SotiId(resData.getSotiId());
                    } else {
                        SupportHistoryOutputBO historyBO
                                = (SupportHistoryOutputBO) historyList.get(getSelectedRowIndex());
                        // 東西OPC識別CD
                        cp.setA020900eandwOpcDistingCd(resData.getOpssbtCd());
                        // ブロックCD
                        cp.setblockBranchCd(historyBO.getSitenCd());
                        // 県域CD
                        cp.setkenikiBranchCd(historyBO.getEigyoCd());
                        // サービスセンタCD
                        cp.setscCd(historyBO.getScCd());
                        // ビルID
                        cp.setbilId(historyBO.getBillId());
                        // 監視装置ＩＤ
                        cp.setA020900SotiId(historyBO.getSotiId());
                    }

                    // Ｂ系装置情報画面へ遷移します。
                    try {
                        if (MHH.isDebug()) {
                            MHH.debug("[対応情報詳細画面]⇒[Ｂ系装置情報画面]: " + cp);
                        }
                        frame.setVisible(true);
                        frame.receiveParentParameter(cp);
                        frame.displayBkupEquipInfo();
                    } catch (Exception ex) {
                        writeErrorLog(ex);
                        frame.setVisible(false);
                        frame.dispose();
                    }
                }
            });
        }
        return bMachineinfoMenuItem;
    }

    /**
     * <p>[概 要] マクロ警報情報メニューアイテムを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return マクロ警報情報メニューアイテム
     */
    private BaseMenuItem getMacroWarnninginfoMenuItem() {
        if (macroWarnninginfoMenuItem == null) {
            macroWarnninginfoMenuItem = new BaseMenuItem();
            macroWarnninginfoMenuItem.setText("マクロ警報情報");
            macroWarnninginfoMenuItem.setSize(110, 25);
            macroWarnninginfoMenuItem.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    MacroAlarmCondDispCL frame = new MacroAlarmCondDispCL();
                    MacroAlarmCondDispCP cp = new MacroAlarmCondDispCP();
                    int cnt = getSelectedCount();
                    if (cnt == 0) {
                        // 東西OPC識別CD
                        cp.setA070100eandwOpCDistingCD(resData.getOpssbtCd());
                        // ブロックCD
                        cp.setBlockBranchCD(resData.getSitenCd());
                        // 県域CD
                        cp.setkenikiBranchCD(resData.getEigyoCd());
                        // サービスセンタCD
                        cp.setscCD(resData.getScCd());
                        // ビルID
                        cp.setA070100BillID(resData.getBillId());
                        // 警報履歴ＩＤ
                        cp.setA070100AlarmHistoryID(resData.getKeihoId());
                    } else {
                        SupportHistoryOutputBO historyBO
                                = (SupportHistoryOutputBO) historyList.get(getSelectedRowIndex());
                        // 東西OPC識別CD
                        cp.setA070100eandwOpCDistingCD(resData.getOpssbtCd());
                        // ブロックCD
                        cp.setBlockBranchCD(historyBO.getSitenCd());
                        // 県域CD
                        cp.setkenikiBranchCD(historyBO.getEigyoCd());
                        // サービスセンタCD
                        cp.setscCD(historyBO.getScCd());
                        // ビルID
                        cp.setA070100BillID(historyBO.getBillId());
                        // 警報履歴ＩＤ
                        cp.setA070100AlarmHistoryID(resData.getKeihoId());
                    }

                    // マクロ警報情報画面へ遷移します。
                    try {
                        if (MHH.isDebug()) {
                            MHH.debug("[対応情報詳細画面]⇒[マクロ警報情報画面]: " + cp);
                        }
                        frame.setVisible(true);
                        frame.receiveParentParameter(cp);
                        frame.displayMacroAlarmCondDispInfo();
                    } catch (Exception ex) {
                        writeErrorLog(ex);
                        frame.setVisible(false);
                        frame.dispose();
                    }
                }
            });
        }
        return macroWarnninginfoMenuItem;
    }

    /**
     * <p>[概 要] 計測情報のメニューアイテムを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 計測情報のメニューアイテム
     */
    private BaseMenuItem getKeisokuinfoMenuItem() {
        if (keisokuinfoMenuItem == null) {
            keisokuinfoMenuItem = new BaseMenuItem();
            keisokuinfoMenuItem.setText("計測情報");
            keisokuinfoMenuItem.setSize(110, 25);
            final AbstractFrame pframe = this;
            keisokuinfoMenuItem.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    SupportHistoryOutputBO historyBO
                            = (SupportHistoryOutputBO) historyList.get(getSelectedRowIndex());
                    List keisokuList = getKeisokuInfoList(resBO.getKeisokuMap(), historyBO.getTaiouRid());
                    DispMeasuredInfoCL frame = new DispMeasuredInfoCL(pframe,
                            keisokuList,
                            historyBO.getTaiouRid());
                    frame.displayMeasuredInfo(pframe);
                }
            });
        }
        return keisokuinfoMenuItem;
    }

    /**
     * <p>[概 要] 診断情報メニューアイテムを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 診断情報メニューアイテム
     */
    private BaseMenuItem getinfoMenuItem() {
        if (infoMenuItem == null) {
            infoMenuItem = new BaseMenuItem();
            infoMenuItem.setText("診断情報");
            infoMenuItem.setSize(110, 25);
            final AbstractFrame pframe = this;
            infoMenuItem.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    CheckInfoDispCL frame = new CheckInfoDispCL();
                    CheckInfoDispCP cp = new CheckInfoDispCP();

                    SupportHistoryOutputBO historyBO
                            = (SupportHistoryOutputBO) historyList.get(getSelectedRowIndex());

                    // サーバ受信電文
                    ICsMessage csMessage = null;

                    // サーバからのレスポンス電文
                    SComSotiTreeGetBO res = null;

                    // サーバリクエスト情報の編集します。
                    SComSotiTreeGetBO request = new SComSotiTreeGetBO();
                    // 送信元機能名をセット
                    request.setSenderFunctionId(FUNCTION_ID);
                    request.setSenderFunctionName(FUNCTION_NAME);
                    // メッセージIDをセットする
                    request.setMessageId(MESSAGE_ID);

                    // 東西ＯＰＣ識別ＣＤをセット
                    request.setOpcSbtCd(historyBO.getOpssbtCd());

                    request.setSotiId(historyBO.getSotiId());
                    request.setDesisionType(AbstractSupportRequestMsgBO.DESISION_TYPE_P_5);

                    if (MHH.isDebug()) {
                        MHH.debug("リクエスト電文をセットしました。" + request.toString());
                    }
                    // サーバから電文を受信します。
                    try  {

                        if (request != null) {
                            csMessage = (CommunicationClient.getInstance()).sendReceiveByTempraryPath(request);
                        }

                        if (csMessage != null && csMessage instanceof SComSotiTreeGetBO) {
                            res = (SComSotiTreeGetBO) csMessage;
                            if (MHH.isDebug()) {
                                MHH.debug("取得情報(親監視装置)" + res.getParentSotiId());
                            }
                        }

                        if (res.getProcessResult() != null
                                && res.getProcessResult().equals(ProcessResultConstants.ERROR)) {
                            writeConnectFatalErrorLog(pframe);
                            // ダイアログ表示
                            dialog = BaseDialog.createDialog(pframe,
                                    FUNCTION_NAME,
                                    null,
                                    DialogConstants.BUTTON_KIND_OK,
                                    DialogConstants.MESSAGE_KIND_ERROR,
                                    res.getDialogMessageId(),
                                    res.getDialogMessage());

                            dialog.showDialog();
                        } else {

                            // 画面間パラメータを編集します。
                            editCheckInfoDispCP(cp, historyBO, res);

                            // 診断情報画面へ遷移します。
                            if (MHH.isDebug()) {
                                MHH.debug("[対応情報詳細画面]⇒[診断情報画面]: " + cp);
                            }
                            frame.setVisible(true);
                            frame.receiveParentParameter(cp);
                            frame.displayCheckInfoDisp();
                        }
                    } catch (ConnectException ex) {
                        writeConnectFatalErrorLog(pframe);
                        frame.setVisible(false);
                        frame.dispose();

                    } catch (ClientTimeoutException ex) {
                        writeConnectFatalErrorLog(pframe);
                        frame.setVisible(false);
                        frame.dispose();

                    } catch (Exception ex) {
                        writeErrorLog(ex);
                        frame.setVisible(false);
                        frame.dispose();
                    } finally {
                        if (MHH.isDebug()) {
                            MHH.debug("SupportInfoCL P5 end");
                        }
                    }

                }
            });
        }
        return infoMenuItem;
    }

    /**
     * <p>[概 要] 画面間パラメータ（診断情報）を編集します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param cp 診断情報表示画面受取パラメータ
     * @param historyBO 対応履歴ＢＯ
     * @param res 装置階層取得処理ＢＯ
     */
    private void editCheckInfoDispCP(CheckInfoDispCP cp,  SupportHistoryOutputBO historyBO, SComSotiTreeGetBO res) {

        // 東西ＯＰＣ識別ＣＤ
        cp.setOpssbtCd(resData.getOpssbtCd());

        // ブロックCD
        cp.setSitenCd(historyBO.getSitenCd());

        // ブロックCD名称
        cp.setSitenNm(historyBO.getSitenNm());

        // 県域CD
        cp.setEigyoCd(historyBO.getEigyoCd());

        // 県域名称
        cp.setEigyoNm(historyBO.getEigyoNm());

        // サービスセンタCD
        cp.setScCd(historyBO.getScCd());

        // サービスセンタ名称
        cp.setScNm(historyBO.getScNm());

        // 資産管理会社ＣＤ
        cp.setSisnkaiCd(historyBO.getSisnkaiBkCd());

        // 資産管理会社名称
        cp.setSisnkaiNm(historyBO.getSisnkaiBkNm());

        // ビルID
        cp.setBillId(historyBO.getBillId());

        // ビル名称
        cp.setBillNm(historyBO.getBillTaNm());

        // ビル読み仮名
        cp.setBillKnm(historyBO.getBillKnm());

        // ビルランクＣＤ
        cp.setBlrankCd(historyBO.getBlrankCd());

        // ビルランク名称
        cp.setBlrankNm(historyBO.getBlrankNm());

        // ビル名称
        cp.setBillNm(historyBO.getBillTaNm());

        // 設置フロアCD
        cp.setFloorCd(historyBO.getFloorCd());

        // 設置フロア名称
        cp.setFloorNm(historyBO.getFloorTaNm());

        // 監視装置ID
        if (res != null && res.getParentSotiId() != null) {
            cp.setSotiId(res.getParentSotiId());
        } else {
            cp.setSotiId(historyBO.getSotiId());
        }

        // 子監視装置ＩＤ
        if (res != null && res.getParentSotiId() != null) {
            cp.setKoSotiId(historyBO.getSotiId());
        } else {
            cp.setKoSotiId(null);
        }

        // 対応装置名称
        cp.setSotNm1(historyBO.getTaiouSotNm());

        // 監視装置名称(個別)
        cp.setSotNm2(historyBO.getSotNm2());

        // 号器
        cp.setGoki(historyBO.getGoki());

        // 設備資産管理会社ＣＤ
        cp.setSisnkaiCd2(historyBO.getSisnkaiSotaCd());

        // 設備資産管理会社名称
        cp.setSisnkaiNm2(historyBO.getSisnkaiTaNm());

        // 設備資産管理事業所ＣＤ
        cp.setSisnjgshCd(historyBO.getSisnjgshCd());

        // 設備資産管理事業所名称
        cp.setSisnjgshNm(historyBO.getSisnjgshNm());

        // 診断グループ識別
        cp.setShindanG(historyBO.getShindanG());
    }

    /**
     * <p>[概 要] 連絡のポップアップメニューを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 連絡のポップアップメニュー
     */
    private BasePopupMenu getrennrakuPopupMenu() {
        if (rennrakuPopupMenu == null) {
            rennrakuPopupMenu = new BasePopupMenu();
            rennrakuPopupMenu.add(getCustContactListOfEquipMenuItem());
            rennrakuPopupMenu.add(getcustContactListOfBillMenuItem());
            rennrakuPopupMenu.add(getNTTFFEContactListMenuItem());
            rennrakuPopupMenu.add(getEPCContactListMenuItem());
            rennrakuPopupMenu.add(getMakerContactListMenuItem());
            rennrakuPopupMenu.add(getrennrakuPostMenuItem());
            rennrakuPopupMenu.addPopupMenuListener(new PopupMenuListener() {
                public void popupMenuWillBecomeVisible(PopupMenuEvent e) {
                    menuCount++;
                }
                public void popupMenuWillBecomeInvisible(PopupMenuEvent e) {
                    menuCount--;
                }
                public void popupMenuCanceled(PopupMenuEvent e) {
                }
            });
        }
        return rennrakuPopupMenu;
    }

    /**
     * <p>[概 要] お客様連絡（設備）メニューアイテムを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return お客様連絡（設備）メニューアイテム
     */
    private BaseMenuItem getCustContactListOfEquipMenuItem() {
        if (custContactlistOfEquipMenuItem == null) {
            custContactlistOfEquipMenuItem = new BaseMenuItem();
            custContactlistOfEquipMenuItem.setText("お客様連絡（設備）");
            custContactlistOfEquipMenuItem.setSize(110, 25);
            //CWK2-0010PT2 削除行
//            final AbstractFrame pframe = this;
            custContactlistOfEquipMenuItem.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    // CWK2-0047 PT2 削除行
//                    CustContactListOfEquipCL frame = new CustContactListOfEquipCL();
                    CustContactListOfEquipCP cp = new CustContactListOfEquipCP();
                    // 画面ID
                    // CWK2-0135 SI4 修正開始
//                    cp.setGamenId(paramCP.getGamenId());
                    cp.setGamenId(FUNCTION_ID);
                    // CWK2-0135 SI4 修正終了

                    // 東西ＯＰＣ区分ＣＤ
                    cp.setOpcSbtCd(resData.getOpssbtCd());

                    // CWK2-0208 SI4 修正開始
                    // 対応基本ID
//                    if (!isFromKansi(paramCP.getGamenId())) {
//                        cp.setTaiouId(resData.getTaiouId());
//                    }
                    cp.setTaiouId(resData.getTaiouId());
                    // CWK2-0208 SI4 修正終了

                    // エリア
                    cp.setSitenCd(resData.getSitenCd());

                    // 県域
                    cp.setEigyoCd(resData.getEigyoCd());

                    // サービスセンタ
                    cp.setScCd(resData.getScCd());

                    // ビルID
                    cp.setBillId(resData.getBillId());

                    // 監視装置ID
                    cp.setSotiId(resData.getSotiId());

                    // ビルID
                    if (resData.getBillId() != null) {
                        cp.setBillId(resData.getBillId());
                    }
                    // 監視装置ID
                    if (resData.getSotiId() != null) {
                        cp.setSotiId(resData.getSotiId());
                    }
                    // ビル名称
                    if (resData.getBillTaNm() != null) {
                        cp.setBillTaNm(resData.getBillTaNm());
                    }
                    // 設置フロアＣＤ
                    cp.setFloorCd(resData.getFloorCd());

                    // 設置フロア名称
                    if (resData.getFloorTaNm() != null) {
                        cp.setFloorTaNm(resData.getFloorTaNm());
                    }
                    // 警報内容
                    if (resData.getKeihouTaNm() != null) {
                        cp.setKeihouTaNm(resData.getKeihouTaNm());
                    }
                    // 警報種別
                    if (resData.getKeihousbtNm() != null) {
                        cp.setKeihousbtNm(resData.getKeihousbtNm());
                    }
                    // 資産管理事業所ＣＤ
                    cp.setSisnjgshCd(resData.getSisnjgshCd());

                    // 資産管理会社ＣＤ（ビル）
                    cp.setSisnkaiCd(resData.getSisnkaiCd());

                    // 資産管理会社ＣＤ（混在）
                    cp.setSisnkaiSotaCd(resData.getSisnkaiSotaCd());

                    // 資産管理会社名称（混在）
                    if (resData.getSisnkaiTaNm() != null) {
                        cp.setSisnkaiTaNm(resData.getSisnkaiTaNm());
                    }
                    // 対応分類名称
                    if (resData.getTaioubunruiNm() != null) {
                        cp.setTaioubunruiNm(resData.getTaioubunruiNm());
                    }
                    // 対応装置名称
                    if (resData.getTaiouSotNm() != null) {
                        cp.setTaiouSotNm(resData.getTaiouSotNm());
                    }
                    // CWK2-0047 PT2 追加開始
                    CustContactListOfEquipCL frame = null;
                    try {
                        frame = (CustContactListOfEquipCL)FrameFactory.createOrShow(SupportInfoCL.this,
                                                                                    CustContactListOfEquipCL.class,
                                                                                    cp);
                    } catch (AlreadyCreatedException e1) {
                        // 他で既に開かれている。
                        return;
                    } catch (TransitionException e1) {
                        // ログ出力、ダイアログ表示は共通部品で実施。
                        return;
                    }
                    // CWK2-0047 PT2 追加終了
                    // お客様連絡（設備）画面へ遷移します。
                    try {
                        if (MHH.isDebug()) {
                            MHH.debug("[対応情報詳細画面]⇒[お客様連絡（設備）画面]: " + cp);
                        }
                        frame.setVisible(true);
                        frame.receiveParameter(cp);
                    } catch (Exception ex) {
                        writeErrorLog(ex);
                        frame.setVisible(false);
                        frame.dispose();
                    }
                }
            });
        }
        return custContactlistOfEquipMenuItem;
    }

    /**
     * <p>[概 要] お客様連絡（ビル）メニューアイテムを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return お客様連絡（ビル）メニューアイテム
     */
    private BaseMenuItem getcustContactListOfBillMenuItem() {
        if (custContactListOfBillMenuItem == null) {
            custContactListOfBillMenuItem = new BaseMenuItem();
            custContactListOfBillMenuItem.setText("お客様連絡（ビル）");
            custContactListOfBillMenuItem.setSize(110, 25);
            //CWK2-0010PT2 削除行
//            final AbstractFrame pframe = this;
            custContactListOfBillMenuItem.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    // CWK2-0048 PT2 削除行
//                    CustContactListOfBillCL frame = new CustContactListOfBillCL();
                    CustContactListOfBillCP cp = new CustContactListOfBillCP();

                    // 画面ID
                    // CWK2-0135 SI4 修正開始
//                  cp.setGamenId(paramCP.getGamenId());
                    cp.setGamenId(FUNCTION_ID);
                    // CWK2-0135 SI4 修正終了

                    // 東西ＯＰＣ区分ＣＤ
                    cp.setOpcSbtCd(resData.getOpssbtCd());

                    // 対応基本ID
                    // CWK2-0207 SI4 修正開始
//                    if (!isFromKansi(paramCP.getGamenId())) {
//                        cp.setTaiouId(resData.getTaiouId());
//                    }
                    cp.setTaiouId(resData.getTaiouId());
                    // CWK2-0207 SI4 修正終了

                    // エリア
                    cp.setSitenCd(resData.getSitenCd());

                    // 県域
                    cp.setEigyoCd(resData.getEigyoCd());

                    // サービスセンタ
                    cp.setScCd(resData.getScCd());

                    // ビルID
                    if (resData.getBillId() != null) {
                        cp.setBillId(resData.getBillId());
                    }
                    // 監視装置ID
                    if (resData.getSotiId() != null) {
                        cp.setSotiId(resData.getSotiId());
                    }
                    // ビル名称
                    if (resData.getBillTaNm() != null) {
                        cp.setBillTaNm(resData.getBillTaNm());
                    }
                    // 設置フロアＣＤ
                    cp.setFloorCd(resData.getFloorCd());

                    // 設置フロア名称
                    if (resData.getFloorTaNm() != null) {
                        cp.setFloorTaNm(resData.getFloorTaNm());
                    }
                    // 警報内容
                    if (resData.getKeihouTaNm() != null) {
                        cp.setKeihouTaNm(resData.getKeihouTaNm());
                    }
                    // 警報種別
                    if (resData.getKeihousbtNm() != null) {
                        cp.setKeihousbtNm(resData.getKeihousbtNm());
                    }
                    // 資産管理事業所ＣＤ
                    cp.setSisnjgshCd(resData.getSisnjgshCd());

                    // 資産管理会社ＣＤ（ビル）
                    cp.setSisnkaiCd(resData.getSisnkaiCd());

                    // 資産管理会社ＣＤ（混在）
                    cp.setSisnkaiSotaCd(resData.getSisnkaiSotaCd());

                    // 資産管理会社名称（混在）
                    if (resData.getSisnkaiTaNm() != null) {
                        cp.setSisnkaiTaNm(resData.getSisnkaiTaNm());
                    }
                    // 対応分類名称
                    if (resData.getTaioubunruiNm() != null) {
                        cp.setTaioubunruiNm(resData.getTaioubunruiNm());
                    }
                    // 対応装置名称
                    if (resData.getTaiouSotNm() != null) {
                        cp.setTaiouSotNm(resData.getTaiouSotNm());
                    }
                    // CWK2-0048 PT2 追加開始
                    CustContactListOfBillCL frame = null;
                    try {
                        frame = (CustContactListOfBillCL)FrameFactory.createOrShow(SupportInfoCL.this,
                                                                                   CustContactListOfBillCL.class,
                                                                                   cp);
                    } catch (AlreadyCreatedException e1) {
                        // 他で既に開かれている。
                        return;
                    } catch (TransitionException e1) {
                        // ログ出力、ダイアログ表示は共通部品で実施。
                        return;
                    }
                    // CWK2-0048 PT2 追加終了
                    // お客様連絡（ビル）画面へ遷移します。
                    try {
                        if (MHH.isDebug()) {
                            MHH.debug("[対応情報詳細画面]⇒[お客様連絡（ビル）画面]: " + cp);
                        }
                        frame.setVisible(true);
                        frame.receiveParameter(cp);
                    } catch (Exception ex) {
                        writeErrorLog(ex);
                        frame.setVisible(false);
                        frame.dispose();
                    }
                }
            });
        }
        return custContactListOfBillMenuItem;
    }

    /**
     * <p>[概 要] 社内連絡メニューアイテムを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 社内連絡メニューアイテム
     */
    private BaseMenuItem getNTTFFEContactListMenuItem() {
        if (nttFFEContactListMenuItem == null) {
            nttFFEContactListMenuItem = new BaseMenuItem();
            //v2_2-18変更行
            //nttFFEContactListMenuItem.setText("Ｆ／ＦＥ連絡");
            nttFFEContactListMenuItem.setText("社内連絡");
            nttFFEContactListMenuItem.setSize(110, 25);
            //CWK2-0010PT2 削除行
//            final AbstractFrame pframe = this;
            nttFFEContactListMenuItem.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    // CWK2-0066 FC 削除行
//                    NTTFFEContactListCL frame = new NTTFFEContactListCL();
                    NTTFFEContactListCP cp = new NTTFFEContactListCP();
                    // 画面ID
                    // CWK2-0135 SI4 修正開始
//                  cp.setGamenId(paramCP.getGamenId());
                    cp.setGamenId(FUNCTION_ID);
                    // CWK2-0135 SI4 修正終了

                    // 東西ＯＰＣ区分ＣＤ
                    cp.setOpcSbtCd(resData.getOpssbtCd());

                    // CWK2-0209 SI4 修正開始
                    // 対応基本ID
//                    if (!isFromKansi(paramCP.getGamenId())) {
//                        cp.setTaiouId(resData.getTaiouId());
//                    }
                    cp.setTaiouId(resData.getTaiouId());
                    // CWK2-0209 SI4 修正終了

                    // エリア
                    cp.setSitenCd(resData.getSitenCd());

                    // 県域
                    cp.setEigyoCd(resData.getEigyoCd());

                    // サービスセンタ
                    cp.setScCd(resData.getScCd());

                    // ビルID
                    cp.setBillId(resData.getBillId());

                    // 監視装置ID
                    if (resData.getSotiId() != null) {
                        cp.setSotiId(resData.getSotiId());
                    }
                    // ビル名称
                    if (resData.getBillTaNm() != null) {
                        cp.setBillTaNm(resData.getBillTaNm());
                    }
                    // 設置フロアＣＤ
                    cp.setFloorCd(resData.getFloorCd());

                    // 設置フロア名称
                    if (resData.getFloorTaNm() != null) {
                        cp.setFloorTaNm(resData.getFloorTaNm());
                    }
                    // 警報内容
                    if (resData.getKeihouTaNm() != null) {
                        cp.setKeihouTaNm(resData.getKeihouTaNm());
                    }
                    // 警報種別
                    if (resData.getKeihousbtNm() != null) {
                        cp.setKeihousbtNm(resData.getKeihousbtNm());
                    }
                    // 資産管理事業所ＣＤ
                    cp.setSisnjgshCd(resData.getSisnjgshCd());

                    // 資産管理会社ＣＤ（ビル）
                    cp.setSisnkaiCd(resData.getSisnkaiCd());

                    // 資産管理会社ＣＤ（混在）
                    cp.setSisnkaiSotaCd(resData.getSisnkaiSotaCd());

                    // 資産管理会社名称（混在）
                    if (resData.getSisnkaiTaNm() != null) {
                        cp.setSisnkaiTaNm(resData.getSisnkaiTaNm());
                    }
                    // 対応分類名称
                    if (resData.getTaioubunruiNm() != null) {
                        cp.setTaioubunruiNm(resData.getTaioubunruiNm());
                    }
                    // 対応装置名称
                    if (resData.getTaiouSotNm() != null) {
                        cp.setTaiouSotNm(resData.getTaiouSotNm());
                    }
                    // CWK2-0066 FC 追加開始
                    NTTFFEContactListCL frame = null;
                    try {
                        frame = (NTTFFEContactListCL)FrameFactory.createOrShow(SupportInfoCL.this,
                                                                               NTTFFEContactListCL.class,
                                                                               cp);
                    } catch (AlreadyCreatedException e1) {
                        // 他で既に開かれている。
                        return;
                    } catch (TransitionException e1) {
                        // ログ出力、ダイアログ表示は共通部品で実施。
                        return;
                    }
                    // CWK2-0066 FC 追加終了
                    // 社内連絡画面へ遷移します。
                    try {
                        if (MHH.isDebug()) {
                            //v2_2-18変更行
                            //MHH.debug("[対応情報詳細画面]⇒[Ｆ／ＦＥ連絡画面]: " + cp);
                            MHH.debug("[対応情報詳細画面]⇒[社内連絡画面]: " + cp);
                        }
                        frame.setVisible(true);
                        frame.receiveParameter(cp);
                    } catch (Exception ex) {
                        writeErrorLog(ex);
                        frame.setVisible(false);
                        frame.dispose();
                    }
                }
            });
        }
        return nttFFEContactListMenuItem;
    }

    /**
     * <p>[概 要] 電力会社連絡メニューアイテムを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 電力会社連絡メニューアイテム
     */
    private BaseMenuItem getEPCContactListMenuItem() {
        if (epcContactListMenuItem == null) {
            epcContactListMenuItem = new BaseMenuItem();
            epcContactListMenuItem.setText("電力会社連絡");
            epcContactListMenuItem.setSize(110, 25);
            final AbstractFrame pframe = this;
            epcContactListMenuItem.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    // CWK2-0049PT2 削除行
//                    EPCContactListCL frame = new EPCContactListCL();
                    EPCContactListInitCP cp = new EPCContactListInitCP();
                    // 画面ID
                    // CWK2-0135 SI4 修正開始
//                  cp.setGamenId(paramCP.getGamenId());
                    cp.setGamenId(FUNCTION_ID);
                    // CWK2-0135 SI4 修正終了
                    // 東西ＯＰＣ区分ＣＤ
                    cp.setOpcSbtCd(resData.getOpssbtCd());
                    // 対応基本ID
                    // CWK2-0206 SI4 修正開始
//                    if (!isFromKansi(paramCP.getGamenId())) {
//                        cp.setTaiouId(resData.getTaiouId());
//                    }
                    cp.setTaiouId(resData.getTaiouId());
                    // CWK2-0206 SI4 修正終了
                    // エリア
                    cp.setSitenCd(resData.getSitenCd());
                    // 県域
                    cp.setEigyoCd(resData.getEigyoCd());
                    // サービスセンタ
                    cp.setScCd(resData.getScCd());
                    // ビルID
                    cp.setBillId(resData.getBillId());
                    // 装置ID
                    cp.setSotiId(resData.getSotiId());
                    // 警報ID
                    cp.setKeihoId(resData.getKeihoId());
                    // 監視装置ID
                    if (resData.getSotiId() != null) {
                        cp.setSotiId(resData.getSotiId());
                    }
                    // ビル名称
                    if (resData.getBillTaNm() != null) {
                        cp.setBillTaNm(resData.getBillTaNm());
                    }
                    // 設置フロアＣＤ
                    cp.setFloorCd(resData.getFloorCd());

                    // 設置フロア名称
                    if (resData.getFloorTaNm() != null) {
                        cp.setFloorTaNm(resData.getFloorTaNm());
                    }
                    // 警報内容
                    if (resData.getKeihouTaNm() != null) {
                        cp.setKeihouTaNm(resData.getKeihouTaNm());
                    }
                    // 警報種別
                    if (resData.getKeihousbtNm() != null) {
                        cp.setKeihousbtNm(resData.getKeihousbtNm());
                    }
                    // 資産管理事業所ＣＤ
                    cp.setSisnjgshCd(resData.getSisnjgshCd());

                    // 資産管理会社ＣＤ（ビル）
                    cp.setSisnkaiCd(resData.getSisnkaiCd());

                    // 資産管理会社ＣＤ（混在）
                    cp.setSisnkaiSotaCd(resData.getSisnkaiSotaCd());

                    // 資産管理会社名称（混在）
                    if (resData.getSisnkaiTaNm() != null) {
                        cp.setSisnkaiTaNm(resData.getSisnkaiTaNm());
                    }
                    // 対応分類名称
                    if (resData.getTaioubunruiNm() != null) {
                        cp.setTaioubunruiNm(resData.getTaioubunruiNm());
                    }
                    // 対応装置名称
                    if (resData.getTaiouSotNm() != null) {
                        cp.setTaiouSotNm(resData.getTaiouSotNm());
                    }

                    // CWK2-0049PT2 追加開始
                    EPCContactListCL frame = null;
                    try {
                        frame = (EPCContactListCL)FrameFactory.createOrShow(SupportInfoCL.this,
                                                                            EPCContactListCL.class,
                                                                            cp);
                    } catch (AlreadyCreatedException e1) {
                        // 他で既に開かれている。
                        return;
                    } catch (TransitionException e1) {
                        // ログ出力、ダイアログ表示は共通部品で実施。
                        return;
                    }
                    // CWK2-0049PT2 追加終了

                    // 電力会社連絡先一覧画面へ遷移します。
                    try {
                        if (MHH.isDebug()) {
                            MHH.debug("[対応情報詳細画面]⇒[電力会社連絡先一覧画面]: " + cp);
                        }
                        frame.setVisible(true);
                        frame.receiveParameter(pframe, cp);
                    } catch (Exception ex) {
                        writeErrorLog(ex);
                        frame.setVisible(false);
                        frame.dispose();
                    }
                }
            });
        }
        return epcContactListMenuItem;
    }

    /**
     * <p>[概 要] メーカ連絡メニューアイテムを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return メーカ連絡メニューアイテム
     */
    private BaseMenuItem getMakerContactListMenuItem() {
        if (makerContactListMenuItem == null) {
            makerContactListMenuItem = new BaseMenuItem();
            makerContactListMenuItem.setText("メーカ連絡");
            makerContactListMenuItem.setSize(110, 25);
            final AbstractFrame pframe = this;
            makerContactListMenuItem.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    // CWK2-0050 PT2 削除行
//                    MakerContactListCL cl = new MakerContactListCL();
                    MakerContactListInitCP cp = new MakerContactListInitCP();
                    // 画面ID
                    // CWK2-0135 SI4 修正開始
//                  cp.setGamenId(paramCP.getGamenId());
                    cp.setGamenId(FUNCTION_ID);
                    // CWK2-0135 SI4 修正終了
                    // 東西ＯＰＣ区分ＣＤ
                    cp.setOpcSbtCd(resData.getOpssbtCd());
                    // 対応基本ID
                    // CWK2-0210 SI4 修正開始
//                    if (!isFromKansi(paramCP.getGamenId())) {
//                        cp.setTaiouId(resData.getTaiouId());
//                    }
                    cp.setTaiouId(resData.getTaiouId());
                    // CWK2-0210 SI4 修正終了
                    // エリア
                    cp.setSitenCd(resData.getSitenCd());
                    // 県域
                    cp.setEigyoCd(resData.getEigyoCd());
                    // サービスセンタ
                    cp.setScCd(resData.getScCd());
                    // ビルID
                    cp.setBillId(resData.getBillId());

                    // 監視装置ＩＤ
                    cp.setSotiId(resData.getSotiId());
                    // ビル名称
                    if (resData.getBillTaNm() != null) {
                        cp.setBillTaNm(resData.getBillTaNm());
                    }
                    // 設置フロアＣＤ
                    cp.setFloorCd(resData.getFloorCd());

                    // 設置フロア名称
                    if (resData.getFloorTaNm() != null) {
                        cp.setFloorTaNm(resData.getFloorTaNm());
                    }
                    // 警報内容
                    if (resData.getKeihouTaNm() != null) {
                        cp.setKeihouTaNm(resData.getKeihouTaNm());
                    }
                    // 警報種別
                    if (resData.getKeihousbtNm() != null) {
                        cp.setKeihousbtNm(resData.getKeihousbtNm());
                    }
                    // 資産管理事業所ＣＤ
                    cp.setSisnjgshCd(resData.getSisnjgshCd());

                    // 資産管理会社ＣＤ（ビル）
                    cp.setSisnkaiCd(resData.getSisnkaiCd());

                    // 資産管理会社ＣＤ（混在）
                    cp.setSisnkaiSotaCd(resData.getSisnkaiSotaCd());

                    // 資産管理会社名称（混在）
                    if (resData.getSisnkaiTaNm() != null) {
                        cp.setSisnkaiTaNm(resData.getSisnkaiTaNm());
                    }
                    // 対応分類名称
                    if (resData.getTaioubunruiNm() != null) {
                        cp.setTaioubunruiNm(resData.getTaioubunruiNm());
                    }
                    // 対応装置名称
                    if (resData.getTaiouSotNm() != null) {
                        cp.setTaiouSotNm(resData.getTaiouSotNm());
                    }

                    // CWK2-0050 PT2 追加開始
                    MakerContactListCL cl = null;
                    try {
                        cl = (MakerContactListCL)FrameFactory.createOrShow(SupportInfoCL.this,
                                                                           MakerContactListCL.class,
                                                                           cp);
                    } catch (AlreadyCreatedException e1) {
                        // 他で既に開かれている。
                        return;
                    } catch (TransitionException e1) {
                        // ログ出力、ダイアログ表示は共通部品で実施。
                        return;
                    }
                    // CWK2-0050 PT2 追加終了

                    // メーカ連絡先一覧画面へ遷移します。
                    try {
                        if (MHH.isDebug()) {
                            MHH.debug("[対応情報詳細画面]⇒[メーカ連絡先一覧画面]: " + cp);
                        }
                        cl.setVisible(true);
                        cl.receiveParameter(pframe, cp);
                    } catch (Exception ex) {
                        writeErrorLog(ex);
                        cl.setVisible(false);
                        cl.dispose();
                    }
                }
            });
        }
        return makerContactListMenuItem;
    }

    /**
     * <p>[概 要] 連絡・配信メニューアイテムを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 連絡・配信メニューアイテム
     */
    private BaseMenuItem getrennrakuPostMenuItem() {
        if (rennrakuPostMenuItem == null) {
            rennrakuPostMenuItem = new BaseMenuItem();
            rennrakuPostMenuItem.setText("連絡・配信");
            rennrakuPostMenuItem.setSize(110, 25);
            //CWK2-0010PT2 削除行
//            final AbstractFrame pframe = this;
            rennrakuPostMenuItem.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    // CWK2-0051PT2 削除行
//                    ContactListCL cl = new ContactListCL();
                    ContactListCP cp = new ContactListCP();
                    // 画面ID
                    cp.setGamenId(paramCP.getGamenId());

                    // 東西ＯＰＣ区分ＣＤ
                    cp.setOpcSbtCd(resData.getOpssbtCd());

                    // 対応基本ID
                    if (!isFromKansi(paramCP.getGamenId())) {
                        cp.setTaiouId(resData.getTaiouId());
                    }

                    // エリア
                    cp.setSitenCd(resData.getSitenCd());

                    // 県域
                    cp.setEigyoCd(resData.getEigyoCd());

                    // サービスセンタ
                    cp.setScCd(resData.getScCd());

                    // ビルID
                    cp.setBillId(resData.getBillId());

                    // 監視装置ID
                    cp.setSotiId(resData.getSotiId());

                    // フロアCD
                    cp.setFloorCd(resData.getFloorCd());

                    // 号器
                    cp.setGoki(resData.getGoki());
                    // ビル名称
                    if (resData.getBillTaNm() != null) {
                        cp.setBillTaNm(resData.getBillTaNm());
                    }
                    // 設置フロア名称
                    if (resData.getFloorTaNm() != null) {
                        cp.setFloorTaNm(resData.getFloorTaNm());
                    }
                    // 警報内容
                    if (resData.getKeihouTaNm() != null) {
                        cp.setKeihouTaNm(resData.getKeihouTaNm());
                    }
                    // 警報種別
                    if (resData.getKeihousbtNm() != null) {
                        cp.setKeihousbtNm(resData.getKeihousbtNm());
                    }
                    // 資産管理事業所ＣＤ
                    cp.setSisnjgshCd(resData.getSisnjgshCd());

                    // 資産管理会社ＣＤ（ビル）
                    cp.setSisnkaiCd(resData.getSisnkaiCd());

                    // 資産管理会社ＣＤ（混在）
                    cp.setSisnkaiSotaCd(resData.getSisnkaiSotaCd());

                    // 資産管理会社名称（混在）
                    if (resData.getSisnkaiTaNm() != null) {
                        cp.setSisnkaiTaNm(resData.getSisnkaiTaNm());
                    }
                    // 対応分類名称
                    if (resData.getTaioubunruiNm() != null) {
                        cp.setTaioubunruiNm(resData.getTaioubunruiNm());
                    }
                    // 対応装置名称
                    if (resData.getTaiouSotNm() != null) {
                        cp.setTaiouSotNm(resData.getTaiouSotNm());
                    }
                    // CWK2-0051PT2 追加開始
                    ContactListCL cl = null;
                    try {
                        cl = (ContactListCL)FrameFactory.createOrShow(SupportInfoCL.this,
                                                                      ContactListCL.class,
                                                                      cp);
                    } catch (AlreadyCreatedException e1) {
                        // 他で既に開かれている。
                        return;
                    } catch (TransitionException e1) {
                        // ログ出力、ダイアログ表示は共通部品で実施。
                        return;
                    }
                    // CWK2-0051PT2 追加終了

                    // 連絡先一覧画面へ遷移します。
                    try {
                        if (MHH.isDebug()) {
                            MHH.debug("[対応情報詳細画面]⇒[連絡先一覧画面]: " + cp);
                        }
                        cl.setVisible(true);
                        cl.receiveParameter(cp);
                    } catch (Exception ex) {
                        writeErrorLog(ex);
                        cl.setVisible(false);
                        cl.dispose();
                    }

                }
            });
        }
        return rennrakuPostMenuItem;
    }

    /**
     * <p>[概 要] 対応履歴情報テーブルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return BaseTable 対応履歴情報テーブル
     */
    // IV-V1-2-1 削除開始
//    private BaseTable getTable1() {
//        if (table1 == null) {
//            // IV-V1-2-1 削除行
//            //table1 = new BaseTable();
//            // IV-V1-2-1 追加開始
//            int[] columnWidth = {30, 80, 90, 270, 260, 260, 200, 45, 45, 45, 45,
//                45, 45, 375, 45, 375, 250, 26, 70, 70, 60, 60, 60, 60, 60, 60};
//            BaseTableDataModel model = new BaseTableDataModel();
//            table1 = new BaseTable(model, columnWidth);
//            
//            
//            // IV-V1-2-1 追加終了
//            // IV-V1-2-1 削除行
//            //createTableHeader();
//
//            table1.setEnabled(true);
//
//            table1.setBounds(12, 20, 940, 270);
//        }
//        table1.repaint();
//        return table1;
//    }
    // IV-V1-2-1 削除終了

    /**
     * <p>[概 要] メインパネルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return BasePanel メインパネル
     */
    private BasePanel getMainPanel() {
        if (mainPanel == null) {
            mainPanel = new BasePanel();
            mainPanel.setLayout(null);

            mainPanel.add(getButton1(), null);
            mainPanel.add(getButton2(), null);
            // IV-V1-2-1 削除行
            //mainPanel.add(getButton3(), null);
            // IV-V1-2-1 追加行
            mainPanel.add(getButton8(), null);
            mainPanel.add(getButton4(), null);
            mainPanel.add(getButton5(), null);
            mainPanel.add(getButton6(), null);
            mainPanel.add(getButton7(), null);
            mainPanel.add(getLabel25(), null);
            mainPanel.add(getLabel26(), null);

            mainPanel.add(getPanel1(), null);
            mainPanel.add(getPanel2(), null);
            mainPanel.add(getPanel3(), null);
            getTaiouPopupMenu();
            getjyouhouPopupMenu();
            getrennrakuPopupMenu();
        }
        return mainPanel;
    }

    /**
     * <p>[概 要] 対応基本情報パネルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return BasePanel 対応基本情報パネル
     */
    private BasePanel getPanel1() {
        if (panel1 == null) {
            panel1 = new BasePanel();
            panel1.setLayout(null);
            BaseTitledBorder tb = new BaseTitledBorder("対応基本情報");
            panel1.setBorder(tb);
            panel1.setBounds(10, 35, 965, 200);

            panel1.add(getLabel1(), null);
            panel1.add(getText1(), null);

            panel1.add(getLabel2(), null);
            panel1.add(getText2(), null);

            panel1.add(getLabel3(), null);
            panel1.add(getText3(), null);
            panel1.add(getText3a(), null);

            panel1.add(getLabel4(), null);
            panel1.add(getText4(), null);

            panel1.add(getLabel5(), null);
            panel1.add(getText5(), null);

            panel1.add(getLabel6(), null);
            panel1.add(getText6(), null);

            panel1.add(getLabel7(), null);
            panel1.add(getText7(), null);

            panel1.add(getLabel8(), null);
            panel1.add(getText8(), null);

            panel1.add(getLabel9(), null);
            panel1.add(getText9(), null);

            panel1.add(getLabel10(), null);
            panel1.add(getText10a(), null);
            panel1.add(getText10(), null);

            panel1.add(getLabel11(), null);
            panel1.add(getText11(), null);

            panel1.add(getLabel12(), null);
            panel1.add(getText12(), null);

            panel1.add(getLabel13(), null);
            panel1.add(getText13(), null);

            panel1.add(getLabel14(), null);
            panel1.add(getText14(), null);

            panel1.add(getLabel15(), null);
            panel1.add(getText15(), null);

            panel1.add(getLabel16(), null);
            panel1.add(getText16(), null);

            panel1.add(getLabel17(), null);
            panel1.add(getText17(), null);

            //v2_2-50追加開始
            panel1.add(getLabel27(), null);
            panel1.add(getText27(), null);
            //v2_2-50追加終了

            //v2_2-32追加開始
            panel1.add(getLabel28(), null);
            panel1.add(getText28(), null);
            //v2_2-32追加終了
        }
        return panel1;
    }

    /**
     * <p>[概 要] 対応進捗状況パネルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return BasePanel 対応進捗状況パネル
     */
    private BasePanel getPanel2() {
        if (panel2 == null) {
            panel2 = new BasePanel();
            panel2.setLayout(null);

            BaseTitledBorder tb = new BaseTitledBorder("対応進捗状況");
            panel2.setBorder(tb);
            panel2.setBounds(10, 240, 965, 70);

            panel2.add(getLabel18(), null);
            panel2.add(getText18(), null);

            panel2.add(getLabel19(), null);
            panel2.add(getLabel19a(), null);
            panel2.add(getText19(), null);

            panel2.add(getLabel20(), null);
            panel2.add(getLabel20a(), null);
            panel2.add(getText20(), null);

            panel2.add(getLabel21(), null);
            panel2.add(getText21(), null);

            panel2.add(getLabel22(), null);
            panel2.add(getText22(), null);

            panel2.add(getLabel23(), null);
            panel2.add(getText23(), null);

            panel2.add(getLabel24(), null);
            panel2.add(getText24(), null);

        }
        return panel2;
    }

    /**
     * <p>[概 要] 対応履歴情報パネルを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return BasePanel 対応履歴情報パネル
     */
    private BasePanel getPanel3() {
        if (panel3 == null) {
            panel3 = new BasePanel();
            panel3.setLayout(null);

            BaseTitledBorder tb = new BaseTitledBorder("対応履歴情報");
            panel3.setBorder(tb);
            panel3.setBounds(10, 310, 965, 300);
            // IV-V1-2-1 削除行
            //panel3.add(getTable1(), null);
        }
        return panel3;
    }

    /**
     * <p>[概 要] タイムスタンプをYYYY/MM/DD HH:mm:ssの形で返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param ts 変換前の日付
     * @return String 変換後の日付
     */
    private String convTimeStamp(Object ts) {
        String tmp = "";
        if (ts != null) {
            if (ts instanceof String) {
                tmp = (String) ts;
            } else {
                tmp = ts.toString();
            }
        }
        String ret = tmp.replaceAll("-", "/");
        //v2_2-15変更開始
        //if (ret.length() > 16) {
        //    ret = ret.substring(0, 16);
        //}
        if (ret.length() > 19) {
            ret = ret.substring(0, 19);
        }
        //v2_2-15変更終了
        return ret;
    }

    /**
     * <p>[概 要] テーブルのヘッダの設定を行います。</p>
     * <p>[詳 細] カラムヘッダの設定まで行ってください。</p>
     * <p>[備 考] 特にありません。</p>
     */
    // IV-V1-2-1 変更行
    //private void createTableHeader() {
    private BaseTableRowGroup createTableHeader() {

        // 対応日時まで固定
        // IV-V1-2-1 削除開始 
        //table1.setFrozenColumns(3);
        //table1.getCellAreaHandler().setTableCellInfo(new BaseTableCellInfo());
        // IV-V1-2-1 削除終了

        // ヘッダ行(複数行のヘッダをグループ化するためにBaseTableRowGroupを用いる)
        BaseTableRowGroup columnHeader = new BaseTableRowGroup(TABLE_COLUMN_SIZE);

        // ボーダーサイド。
        // IV-V1-2-1 削除行
        //int cellBorderSide;

        // セルスタイル
        BaseCellStyle cellStyle;

        // データ行
        BaseTableRow tablerow;
        
        // IV-V1-2-1 追加行
        MyBevelBorder cellBorder = null;

        for (int i = 0; i < TABLE_COLUMN_HEDAER.length; i++) {

            // カラム数を指定して、行のインスタンスを作成
            tablerow = new BaseTableRow(TABLE_COLUMN_SIZE);

            for (int j = 0; j < TABLE_COLUMN_SIZE; j++) {
                tablerow.setHeight(ROW_HEIGHT);

                // 行オブジェクトにテキストを設定
                tablerow.setValueAt(TABLE_COLUMN_HEDAER[i][j], j);

                // セルスタイルを作成し以下設定する。
                cellStyle = new BaseCellStyle();

                // CWK2-0057 FC 追加開始
                // 1行1７列目の場合("▲")
                if (i == 1 && j == 17) {

                    // 全詳細行非表示ボタンを生成
                    BaseButton buttonAllHidden = new BaseButton(
                            ChngShowBtnConstants.TEXT_HIDDEN);
                    buttonAllHidden.setSize(
                            ChngShowBtnConstants.HEAD_BTN_HEIGHT,
                            ChngShowBtnConstants.HEAD_BTN_WIDTH);
                    // 透過プロパティを設定
                    buttonAllHidden.setContentAreaFilled(false);
                    // 空のボーダを設定
                    buttonAllHidden.setBorder(BorderFactory.createEmptyBorder());
                    // 全詳細行非表示ボタンのアクションを登録
                    buttonAllHidden.addActionListener(new ActionListener() {
                        public void actionPerformed(ActionEvent e) {
                            // 全詳細行非表示実行処理
                            buttonAllHiddenChangedActionPerformed(e, true);
                        }
                    });
                    // 行オブジェクトに全詳細行非表示ボタンを設定
                    tablerow.setValueAt(buttonAllHidden, j);

                    // 2行1７列目の場合("▼")
                } else if (i == 2 && j == 17) {

                    // 全詳細行表示ボタンを生成
                    BaseButton buttonAllShow = new BaseButton(
                            ChngShowBtnConstants.TEXT_SHOW);
                    buttonAllShow.setSize(ChngShowBtnConstants.HEAD_BTN_HEIGHT,
                            ChngShowBtnConstants.HEAD_BTN_WIDTH);
                    // 透過プロパティを設定
                    buttonAllShow.setContentAreaFilled(false);
                    // 空のボーダを設定
                    buttonAllShow.setBorder(BorderFactory.createEmptyBorder());
                    // 全詳細行表示ボタンのアクションを登録
                    buttonAllShow.addActionListener(new ActionListener() {
                        public void actionPerformed(ActionEvent e) {
                            // 全詳細行表示実行処理
                            buttonAllHiddenChangedActionPerformed(e, false);
                        }
                    });
                    // 行オブジェクトに全詳細行表示ボタンを設定
                    tablerow.setValueAt(buttonAllShow, j);
                }
                // CWK2-0057 FC追加終了

                // カラムのボーダー設定変数
                // IV-V1-2-1 削除行
                //cellBorderSide = 0;

                // CWK2-0057 FC 修正開始
//                //左右のボーダー有り。
//                cellBorderSide = cellBorderSide
//                        | JCTableEnum.BORDERSIDE_LEFT
//                        | JCTableEnum.BORDERSIDE_RIGHT;
                // 16列目の場合("▲")
                if (j == 16) {
                    // 16列目のセルの左側にのみボーダーを設定
                    // IV-V1-2-1 変更行
                    //cellBorderSide = cellBorderSide | JCTableEnum.BORDERSIDE_LEFT;
                    cellBorder = new MyBevelBorder(BevelBorder.RAISED, false, true, false, false);
                // 17列目の場合("▼")
                } else if (j == 17) {
                    // 17列目のセルの右側にのみボーダーを設定
                    // IV-V1-2-1 変更行
                    //cellBorderSide = cellBorderSide | JCTableEnum.BORDERSIDE_RIGHT;
                    cellBorder = new MyBevelBorder(BevelBorder.RAISED, false, false, false, true);
                } else {

                    // 左右のボーダーを設定
                    // IV-V1-2-1 変更開始 
                    //cellBorderSide = cellBorderSide
                            //| JCTableEnum.BORDERSIDE_LEFT
                            //| JCTableEnum.BORDERSIDE_RIGHT;
                    cellBorder = new MyBevelBorder(BevelBorder.RAISED, false, true, false, true);
                    // IV-V1-2-1 変更終了
                }
                // CWK2-0057 FC 修正終了

                //上下のボーダー有り。
                if (i == 0) {
                    // IV-V1-2-1 変更開始 
                    //cellBorderSide = cellBorderSide
                            //| JCTableEnum.BORDERSIDE_TOP;
                    cellBorder = new MyBevelBorder(BevelBorder.RAISED, true, cellBorder.isLeftDrawFlag(), false, cellBorder.isRightDrawFlag());
                    // IV-V1-2-1 変更終了
                    if (j == 0 || j == 1 || j == 2 || j == 4
                            || j == 13 || j == 15 || j == 16 || j == 24) {
                        // IV-V1-2-1 変更開始 
                        //cellBorderSide = cellBorderSide
                        //| JCTableEnum.BORDERSIDE_BOTTOM;
                        cellBorder = new MyBevelBorder(BevelBorder.RAISED, cellBorder.isTopDrawFlag(), cellBorder.isLeftDrawFlag(), false, cellBorder.isRightDrawFlag());
                         // IV-V1-2-1 変更終了
                    }
                } else if (i == 3) {
                    // IV-V1-2-1 変更開始 
                    //cellBorderSide = cellBorderSide
                            //| JCTableEnum.BORDERSIDE_BOTTOM;
                    cellBorder = new MyBevelBorder(BevelBorder.RAISED, false, cellBorder.isLeftDrawFlag(), true, cellBorder.isRightDrawFlag());
                    // IV-V1-2-1 変更終了
                }

                // カラムヘッダセルのボーダーサイド設定
                // IV-V1-2-1 変更行
                //cellStyle.setCellBorderSides(cellBorderSide);
                cellStyle.setBorder(cellBorder);
                // セルの編集不可に設定。
                cellStyle.setEditable(false);

                // タイトルの位置を中央に設定。
                // IV-V1-2-1 変更開始
                //cellStyle.setHorizontalAlignment(JCTableEnum.CENTER);
                cellStyle.setHorizontalAlignment(CENTER);
                //cellStyle.setVerticalAlignment(JCTableEnum.CENTER);
                cellStyle.setVerticalAlignment(CENTER);
                cellStyle.setBackground(new Color(205, 205, 205));
                // IV-V1-2-1 変更終了

                // スタイルをセット
                tablerow.setCellStyleAt(cellStyle, j);
            }

            // 作成した行をヘッダーに設定
            columnHeader.addTableRow(tablerow);
        }
        // カラムの幅を作成。
        // IV-V1-2-1 削除開始
        //int[] columnWidth = {30, 80, 90, 270, 260, 260, 200, 45, 45, 45, 45,
        //        45, 45, 375, 45, 375, 250, 26, 70, 70, 60, 60, 60, 60, 60, 60};
        // IV-V1-2-1 削除終了

        // テーブルにヘッダを追加。
        // IV-V1-2-1 削除行
        //table1.setColumnHeader(columnHeader, columnWidth);

        // テーブルのカラムヘッダーのスパン(マージ)を設定
        // IV-V1-2-1 削除開始
//        table1.addSpannedRange(new JCCellRange(0, 0, 3, 0));
//        table1.addSpannedRange(new JCCellRange(0, 1, 3, 1));
//        table1.addSpannedRange(new JCCellRange(0, 2, 3, 2));
//        table1.addSpannedRange(new JCCellRange(0, 4, 3, 4));
//        table1.addSpannedRange(new JCCellRange(0, 13, 3, 13));
//        table1.addSpannedRange(new JCCellRange(0, 15, 3, 15));
//        // CWK2-0057 FC 修正開始
////        table1.addSpannedRange(new JCCellRange(0, 16, 3, 17));
//        table1.addSpannedRange(new JCCellRange(0, 16, 3, 16));
//        // CWK2-0057 FC 修正終了
//        table1.addSpannedRange(new JCCellRange(0, 24, 3, 24));
//
//        // テーブルが選択できないように設定
//        table1.setSelectionPolicy(JCTableEnum.SELECT_NONE);
        // IV-V1-2-1 削除終了
        // IV-V1-2-1 追加行
        return columnHeader;
    }

    /**
     * <p>[概 要] リフレッシュ機能を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void doRefreshDisplay() {
        //スレッドを終了させます。
        if (refreshDisp != null) {
            refreshDisp.cancel();
            refreshDisp = null;
        }
        if (myTimer != null) {
            myTimer.cancel();
            myTimer = null;
        }

        // リフレッシュ機能を開始します。
        myTimer = new Timer();
        refreshDisp = new TimerTask() {
            public void run() {
                getReDisplayData();
            }
        };

        myTimer.schedule(refreshDisp, timerValue);
    }

    /**
     * <p>[概 要] 選択状態リストを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 選択状態
     */
    private boolean[] getSelectedIndex() {
        boolean[] selList = new boolean[checkBoxList.size()];
        for (int i = 0; i < checkBoxList.size(); i++) {
            BaseCheckBox checkBox = (BaseCheckBox) checkBoxList.get(i);
            selList[i] = checkBox.isSelected();
        }
        return selList;
    }

    /**
     * <p>[概 要] 選択数を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 選択行数
     */
    private int getSelectedCount() {
        int cnt = 0;
        for (int i = 0; i < checkBoxList.size(); i++) {
            BaseCheckBox checkBox = (BaseCheckBox) checkBoxList.get(i);
            if (checkBox.isSelected()) {
                cnt++;
            }
        }
        return cnt;
    }

    /**
     * <p>[概 要] 選択行のインディクス（１行のみ）を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 選択行のインディクス
     */
    private int getSelectedRowIndex() {
        int idx = 0;
        for (int i = 0; i < checkBoxList.size(); i++) {
            BaseCheckBox checkBox = (BaseCheckBox) checkBoxList.get(i);
            if (checkBox.isSelected()) {
                idx = i;
                break;
            }
        }
        return idx;
    }

    /**
     * <p>[概 要] チェックボックスと隠しボタンの選択状態を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void setChkAndBtnStatus() {
        if (checkBoxList == null || checkBoxList.size() <= 0) {
            return;
        }
        // チェックボックス
        if (chkBoxStatusSet == null) {
            chkBoxStatusSet = new HashSet();
        }
        if (hiddenBtnStatusSet == null) {
            hiddenBtnStatusSet = new HashSet();
        }
        chkBoxStatusSet.clear();
        hiddenBtnStatusSet.clear();
        for (int i = 0; i < checkBoxList.size(); i++) {
            // チェックボックスの状態
            BaseCheckBox checkBox = (BaseCheckBox) checkBoxList.get(i);
            if (checkBox.isSelected()) {
                chkBoxStatusSet.add(taiouRidList.get(i));
            }
            // 隠しボタンの状態
            if (hiddenButtonMap.containsKey(taiouRidList.get(i))) {
                BaseButton buttonAllHidden
                            = (BaseButton) hiddenButtonMap.get(taiouRidList.get(i));
                String btnText = buttonAllHidden.getText();
                // IV-V1-2-1 変更行
                //if ((SComTableRowGroupActionListener.OPEN_UP_TEXT).equals(btnText)) {
                if ((OPEN_UP_TEXT).equals(btnText)) {
                    hiddenBtnStatusSet.add(taiouRidList.get(i));
                }
            }
        }
    }

    /**
     * <p>[概 要] 履歴検索設定画面起動CPを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 履歴検索設定画面起動CP
     */
    private EventHistorySrchCP getEventHistorySrchCP() {
        EventHistorySrchCP cp = new EventHistorySrchCP();

        // 東西OPC識別CD
        cp.setWeOpcFlg(resData.getOpssbtCd());

        // 対応基本ID
        cp.setTaiouId(resData.getTaiouId());

        // エリア
        cp.setSitenCd(resData.getSitenCd());

        // 県域
        cp.setEigyoCd(resData.getEigyoCd());

        // サービスセンタ
        cp.setScCd(resData.getScCd());

        // ビルID
        cp.setBillId(resData.getBillId());

        // 設置フロア
        cp.setFloorCd(resData.getFloorCd());

        // 監視設備
        cp.setSotiId(resData.getSotiId());

        // 資産管理会社
        cp.setSisnkaiCd(resData.getSisnkaiSotaCd());

        // 資産管理事業所
        cp.setSisnjgshCd(resData.getSisnjgshCd());

        // 装置群ＣＤ
        cp.setSotignCd(resData.getSotignCd());

        return cp;
    }

    /**
     * <p>[概 要] 履歴追加画面起動CPを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 履歴追加画面起動CP
     */
    private SupportEntryCP getSupportHistoryEntryCP() {
        SupportEntryCP cp = new SupportEntryCP();
        // 画面ID
        cp.setGamenId(paramCP.getGamenId());
        // 東西OPC識別CD
        cp.setOpcSbtCd(resData.getOpssbtCd());
        // 対応基本ID
        cp.setTaiouId(resData.getTaiouId());

        return cp;
    }

    /**
     * <p>[概 要] 履歴変更画面起動CPを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param historyBO 選択されたデータ
     * @return 履歴変更画面起動CP
     */
    private SupportEntryCP getSupportHistoryChgCP(SupportHistoryOutputBO historyBO) {
        SupportEntryCP cp = new SupportEntryCP();

        // 画面ID
        cp.setGamenId(paramCP.getGamenId());
        // 東西OPC識別CD
        cp.setOpcSbtCd(resData.getOpssbtCd());
        // 対応基本ID
        cp.setTaiouId(resData.getTaiouId());

        // 対応履歴ID
        cp.setTaiouRid(historyBO.getTaiouRid());
        // エリアが存在すれば、関連ファイル画面に履歴情報を渡します。
        // エリアが存在しない場合は基本情報を渡します。
        if (historyBO.getSitenNm() == null || "－".equals(historyBO.getSitenNm())) {
            cp.setSitenNm(resData.getSitenNm());
            cp.setEigyoNm(resData.getEigyoNm());
            cp.setScNm(resData.getScNm());
            cp.setBillNm(resData.getBillTaNm());
            cp.setFloorNm(resData.getFloorTaNm());
            cp.setTaiouSotNm(resData.getTaiouSotNm());
            cp.setSotNm2(resData.getSotNm2());
            cp.setGoki(resData.getGoki());
        } else {
            cp.setSitenNm(historyBO.getSitenNm());
            cp.setEigyoNm(historyBO.getEigyoNm());
            cp.setScNm(historyBO.getScNm());
            cp.setBillNm(historyBO.getBillTaNm());
            cp.setFloorNm(historyBO.getFloorTaNm());
            cp.setTaiouSotNm(historyBO.getTaiouSotNm());
            cp.setSotNm2(historyBO.getSotNm2());
            cp.setGoki(historyBO.getGoki());
        }

        return cp;
    }

    /**
     * <p>[概 要] 定間隔計測画面起動CPを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param historyBO 選択されたデータ
     * @return 定間隔計測画面起動CP
     */
    private RegIntMeasDispCP getRegIntMeasDispCP(SupportHistoryOutputBO historyBO) {
        RegIntMeasDispCP cp = new RegIntMeasDispCP();
        // 東西OPC識別CD
        cp.setOpssbtCd(resData.getOpssbtCd());

        // ブロックCD
        cp.setSitenCd(historyBO.getSitenCd());

        // 県域CD
        cp.setEigyoCd(historyBO.getEigyoCd());

        // サービスセンタCD
        cp.setScCd(historyBO.getScCd());

        // ビルID
        cp.setBillId(historyBO.getBillId());

        // 監視装置ID
        cp.setSotiId(historyBO.getSotiId());

        return cp;
    }

    /**
     * <p>[概 要] 定間隔計測画面起動CPを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 定間隔計測画面起動CP
     */
    private RegIntMeasDispCP getRegIntMeasDispCPByBasic() {
        RegIntMeasDispCP cp = new RegIntMeasDispCP();
        // 東西OPC識別CD
        cp.setOpssbtCd(resData.getOpssbtCd());
        // ブロックCD
        cp.setSitenCd(resData.getSitenCd());

        // 県域CD
        cp.setEigyoCd(resData.getEigyoCd());

        // サービスセンタCD
        cp.setScCd(resData.getScCd());

        // ビルID
        cp.setBillId(resData.getBillId());

        // 監視装置ID
        cp.setSotiId(resData.getSotiId());
        return cp;
    }
    /**
     * <p>[概 要] 定間隔計測画面を起動します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newCp 定間隔計測画面起動CP
     */
    private void showRegIntMeasDisp(RegIntMeasDispCP newCp) {
        RegIntMeasDispCL frame = new RegIntMeasDispCL();
        // 定間隔計測(設備)画面へ遷移します。
        try {
            frame.setVisible(true);
            frame.receiveParentParameter(newCp);
            frame.displayRegIntMeasDisp();
        } catch (Exception ex) {
            writeErrorLog(ex);
            frame.setVisible(false);
            frame.dispose();
        }
    }

    /**
     * <p>[概 要] 画面遷移エラーのダイアログメッセージを表示します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param code リターンコード
     */
    private void showDialogForStartupOtherGamenError(int code) {
        SimpleDateFormat sdf = new SimpleDateFormat("MM'/'dd' 'HH':'mm");
        dialog = BaseDialog.createDialog(this,
                FUNCTION_NAME,
                sdf.format(new Date()),
                DialogConstants.BUTTON_KIND_OK,
                DialogConstants.MESSAGE_KIND_ERROR,
                MESSAGE_ID_URL_ERROR,
                new String[] {String.valueOf(code)});

        // ダイアログを表示します。
        dialog.showDialog();
    }

    /**
     * <p>[概 要] 通信異常のダイアログメッセージを表示します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/12/07 III-V1-5-11 新規</p>
     */
    private void showDialogForServerConnectError() {
        dialog = BaseDialog.createDialog(this, FUNCTION_NAME, null,
                DialogConstants.BUTTON_KIND_OK, DialogConstants.MESSAGE_KIND_ERROR,
                MESSAGE_ID_CONNECT_EXCEPTION, MESSAGE_PARAM);

        // ダイアログを表示します。
        dialog.showDialog();
    }

    /**
     * <p>[概 要] 東西OPC識別CDの取得が異常のダイアログメッセージを表示します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/12/07 III-V1-5-11 新規</p>
     */
    private void showDialogForGetOpcError() {
        dialog = BaseDialog.createDialog(this, FUNCTION_NAME, null,
                DialogConstants.BUTTON_KIND_OK, DialogConstants.MESSAGE_KIND_ERROR,
                GET_OPC_ERROR);

        // ダイアログを表示します。
        dialog.showDialog();
    }

    /**
     * <p>[概 要] システム異常のダイアログメッセージを表示します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/12/07 III-V1-5-11 新規</p>
     */
    private void showDialogForSysError() {
        dialog = BaseDialog.createDialog(this, FUNCTION_NAME, null,
                DialogConstants.BUTTON_KIND_OK, DialogConstants.MESSAGE_KIND_ERROR,
                MESSAGE_ID_EXCEPTION);

        // ダイアログを表示します。
        dialog.showDialog();
    }

    /**
     * <p>[概 要] 関連ファイル画面起動CPを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 関連ファイル画面起動CP
     */
    private RelatedFileCP getRelatedFileCP() {
        RelatedFileCP cp = new RelatedFileCP();

        int idx = getSelectedRowIndex();
        SupportHistoryOutputBO historyBO
                = (SupportHistoryOutputBO) historyList.get(idx);
        // 東西OPC識別CD
        cp.setOpcSbtCd(resData.getOpssbtCd());
        cp.setTaiouRId(historyBO.getTaiouRid());
        cp.setTaiouNo(resData.getTaiouNo());
        cp.setFuncMode(RelatedFileCP.FUNCMODE_UPDATE);

        // エリアが存在すれば、関連ファイル画面に履歴情報を渡します。
        // エリアが存在しない場合は基本情報を渡します。
        if (historyBO.getSitenNm() == null || "－".equals(historyBO.getSitenNm())) {
            cp.setSitenNm(resData.getSitenNm());
            cp.setEigyoNm(resData.getEigyoNm());
            cp.setScNm(resData.getScNm());
            cp.setBillNm(resData.getBillTaNm());
            cp.setFloorNm(resData.getFloorTaNm());
            cp.setTaiouSotNm(resData.getTaiouSotNm());
            cp.setSotNm2(resData.getSotNm2());
            cp.setGoki(resData.getGoki());
        } else {
            cp.setSitenNm(historyBO.getSitenNm());
            cp.setEigyoNm(historyBO.getEigyoNm());
            cp.setScNm(historyBO.getScNm());
            cp.setBillNm(historyBO.getBillTaNm());
            cp.setFloorNm(historyBO.getFloorTaNm());
            cp.setTaiouSotNm(historyBO.getTaiouSotNm());
            cp.setSotNm2(historyBO.getSotNm2());
            cp.setGoki(historyBO.getGoki());
        }
        return cp;
    }

    /**
     * <p>[概 要] Errorログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param e エラーログの出力原因となった例外
     */
    public void writeErrorLog(Exception e) {
        ErrorLogHelper logHelper = new ErrorLogHelper();
        logHelper.setExecutorName(FUNCTION_NAME);
        logHelper.setUserId((ClientCommonInfo.getInstance()).getUserId());
        logHelper.setMessageId(MESSAGE_ID_EXCEPTION);
        logHelper.setException(e);
        logHelper.writeLog();

        // ダイアログ表示
        dialog = BaseDialog.createDialog(this,
                FUNCTION_NAME,
                null,
                DialogConstants.BUTTON_KIND_OK,
                DialogConstants.MESSAGE_KIND_ERROR,
                MESSAGE_ID_EXCEPTION);

        dialog.showDialog();
    }

    /**
     * <p>[概 要] Errorログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param e エラーログの出力原因となった例外
     */
    public void writeFatalErrorLog(Exception e) {
        // システム異常ログを出力
        FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
        logHelper.setExecutorName(FUNCTION_NAME);
        logHelper.setUserId((ClientCommonInfo.getInstance()).getUserId());
        logHelper.setMessageId(MESSAGE_ID_EXCEPTION);
        logHelper.setException(e);
        logHelper.writeLog();

        // ダイアログ表示
        dialog = BaseDialog.createDialog(this,
                FUNCTION_NAME,
                null,
                DialogConstants.BUTTON_KIND_OK,
                DialogConstants.MESSAGE_KIND_ERROR,
                MESSAGE_ID_EXCEPTION);

        dialog.showDialog();
    }

    /**
     * <p>[概 要] Errorログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param pframe 自画面フレーム
     */
    public void writeConnectFatalErrorLog(AbstractFrame pframe) {
        // システム異常ログを出力
        FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
        logHelper.setExecutorName(FUNCTION_NAME);
        logHelper.setUserId((ClientCommonInfo.getInstance()).getUserId());
        logHelper.setMessageId(CONNECTION_ERROR_LOG);
        logHelper.setMessageValues(new String[] {"端末～業務・配信サーバ"});
        logHelper.writeLog();

        // ダイアログを生成
        dialog = BaseDialog.createDialog(pframe,
                FUNCTION_NAME,
                null,
                DialogConstants.BUTTON_KIND_OK,
                DialogConstants.MESSAGE_KIND_ERROR,
                CONNECTION_ERROR_DIALOG,
                new String[] {"端末", "業務サーバ"});
        // ダイアログを表示します。
        dialog.showDialog();

    }

    /**
     * <p>[概 要] エラーログを出力します。</p>
     * <p>[詳 細] ERRログを出します。</p>
     * <p>[備 考] 処理にエラーが起きた時間を出します。</p>
     * <p>[履 歴] CWK2-0010 PT2 修正により削除</p>
     * @param errId エラーログに出力するID
     */
//    private void setErrorLog(String errId) {
//        // ログ出力
//        ErrorLogHelper logHelper = new ErrorLogHelper();
//        logHelper.setExecutorName(FUNCTION_NAME);
//        logHelper.setUserId((ClientCommonInfo.getInstance()).getUserId());
//        logHelper.setMessageId(errId);
//        logHelper.writeLog();
//    }

    /**
     * <p>[概 要] エラーログを出力します。</p>
     * <p>[詳 細] ERRログを出します。</p>
     * <p>[備 考] 処理にエラーが起きた時間を出します。</p>
     * <p>[履 歴] CWK2-0010 PT2 修正により削除</p>
     * @param errId エラーログに出力するID
     * @param retcode メッセージ埋め込み文字列
     */
//    private void setErrorLog(String errId, String[] retcode) {
//        // ログ出力
//        ErrorLogHelper logHelper = new ErrorLogHelper();
//        logHelper.setExecutorName(FUNCTION_NAME);
//        logHelper.setUserId((ClientCommonInfo.getInstance()).getUserId());
//        logHelper.setMessageId(errId);
//        logHelper.setMessageValues(retcode);
//        logHelper.writeLog();
//    }

    /**
     * <p>[概 要] エラーログを出力します。</p>
     * <p>[詳 細] ERRログを出します。</p>
     * <p>[備 考] 処理にエラーが起きた時間を出します。</p>
     * @param errId エラーログに出力するID
     * @param ex 例外
     */
    private void setErrorLog(String errId, Exception ex) {
        // ログ出力
        ErrorLogHelper logHelper = new ErrorLogHelper();
        logHelper.setExecutorName(FUNCTION_NAME);
        logHelper.setUserId((ClientCommonInfo.getInstance()).getUserId());
        logHelper.setMessageId(errId);
        logHelper.setException(ex);
        logHelper.writeLog();
    }

    /**
     * <p>[概 要] 激甚フラグチェックを行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param opcSbtCd 東西OPC識別コード
     * @return チェック結果
     */
    private boolean isGekijin(int opcSbtCd) {
        if ((opcSbtCd == OpsSbtCdConstants.EAST
            && ClientCommonInfo.getInstance().getEastOpcSvreFlag() == GekijinFlgConstants.CHANGE_DELIVERY)
            || (opcSbtCd == OpsSbtCdConstants.WEST
                && ClientCommonInfo.getInstance().getWestOpcSvreFlag() == GekijinFlgConstants.CHANGE_DELIVERY)) {
            SimpleDateFormat sdf = new SimpleDateFormat("MM'/'dd' 'HH':'mm");
            dialog = BaseDialog.createDialog(this,
                    FUNCTION_NAME,
                    sdf.format(new Date()),
                    DialogConstants.BUTTON_KIND_OK,
                    DialogConstants.MESSAGE_KIND_ERROR,
                    "CZ00116");

            // ダイアログを表示します。
            dialog.showDialog();
            return true;
        }
        return false;
    }

    /**
     * <p>[概 要] 印刷ボタンのアクションを行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void runSupportInftoPrint() {
        // xmlを取得します。
        String xmlFile = null;
        try {
            // v2_2-32 変更開始
            //xmlFile = SupportInfoPrintXmlHelper.getXml(resBO, 3);
            xmlFile = SupportInfoPrintXmlHelper.getXml(resBO, 3, FUNCTION_ID);
            // v2_2-32 変更終了
        } catch (Exception e) {
            // システム異常ログを出力
            setErrorLog(SYSTEM_ERROR_MESSAGE, e);
            // ダイアログ表示
            dialog = BaseDialog.createDialog(this, FUNCTION_NAME,
                (String) null, DialogConstants.BUTTON_KIND_OK,
                DialogConstants.MESSAGE_KIND_ERROR, MESSAGE_ID_OUTPUT_EXCEPTION);
            dialog.showDialog();
            return;
        }

        try {
            // html ファイル出力処理
            SupportInfoPrintXmlHelper.outputHtml(xmlFile, FUNCTION_NAME, FUNCTION_ID, 3);
        } catch (Exception e) {
            // エラーログを出力
            setErrorLog(SYSTEM_ERROR_MESSAGE, e);
            // ダイアログ表示
            dialog = BaseDialog.createDialog(this, FUNCTION_NAME,
                (String) null, DialogConstants.BUTTON_KIND_OK,
                DialogConstants.MESSAGE_KIND_ERROR, MESSAGE_ID_SHOWIE_EXCEPTION);
            dialog.showDialog();
            return;
        }
    }

    /**
     * <p>[概 要] 出力ボタンのアクションを行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected void runSupportInftoFileOutput() {
        try {
            // ファイル出力を行います。
            SupportInfoListFileOutput.outputCsvMain(resBO, this, FUNCTION_NAME, 3);
        } catch (Exception e) {
            // 処理異常ログを出力
            // システム異常ログを出力
            setErrorLog(SYSTEM_ERROR_MESSAGE, e);
            // ダイアログ表示
            dialog = BaseDialog.createDialog(this, FUNCTION_NAME,
                (String) null, DialogConstants.BUTTON_KIND_OK,
                DialogConstants.MESSAGE_KIND_ERROR, MESSAGE_ID_OUTPUT_EXCEPTION);
            dialog.showDialog();
            return;
        }
    }
    
    // IV-V1-2-3 追加開始
    /**
     * <p>[概 要] 対応検索ボタンのアクションを行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    protected void runsupportInfoSearchFileOutput() {
      try {
        // 対応情報検索を行います。
        showSupportInfoSearchCondSetupCL(resData);
      } catch (Exception e) {
          // 処理異常ログを出力
          // システム異常ログを出力
          setErrorLog(SYSTEM_ERROR_MESSAGE, e);
          // ダイアログ表示
          dialog = BaseDialog.createDialog(this, FUNCTION_NAME,
              (String) null, DialogConstants.BUTTON_KIND_OK,
              DialogConstants.MESSAGE_KIND_ERROR, MESSAGE_ID_OUTPUT_EXCEPTION);
          dialog.showDialog();
          return;
      }
  }
    
    /**
     * <p>[概 要] 対応検索条件設定画面を起動します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param resData 対応情報検索結果
     */
    protected void showSupportInfoSearchCondSetupCL(SupportBasicOutputBO resData) {

      SupportInfoSearchCondSetupCL nextFrame = SupportInfoSearchCondSetupCL.getInstance();

      // 画面間パラメータ
      SupportInfoSearchCondSetupCP cp = new SupportInfoSearchCondSetupCP();
      cp.setOpcSbtCd(resData.getOpssbtCd()); // 東西OPC識別CD
      cp.setSitenCd(resData.getSitenCd()); // ブロック支店CD
      cp.setEigyoCd(resData.getEigyoCd());    // 県域支店CD
      cp.setScCd(resData.getScCd());   // サービスセンタCD
      cp.setBillId(resData.getBillId());   // ビルID
      cp.setSotiId(resData.getSotiId());   // 監視装置ID
      cp.setFloorCd(resData.getFloorCd()); // 設置フロアCD
      
      // 画面間パラメータを渡す。
      if (MHH.isDebug()) {
          MHH.debug("[対応情報詳細画面]⇒[対応情報検索設定画面]: " + cp);
      } 

      nextFrame.receiveSearchParameter(this, cp);
      nextFrame.setVisible(true);
      
    }
    // IV-V1-2-3 追加終了

    /**
     * <p>[概 要] メニューアイテムの活性化制御を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param rowIdx 行番号
     * @param historyBO 履歴情報データ
     */
    private void setMenuItemsEnable(int rowIdx, SupportHistoryOutputBO historyBO) {
        // パラメータの取得
        // 対応基本の装置ＩＤ
        String basicSotiId = resData.getSotiId();
        // 対応基本のビルＩＤ
        String basicBillId = resData.getBillId();
        // 対応基本の対応状態
        int basicTaiouJyoutaiCd = resData.getTaiouJyoutai();
        // 情報区分ＣＤ
        int basicJohokbnCd = resData.getJohokbnCd();

        // 対応履歴の装置ＩＤ
        String historySotiId = historyBO.getSotiId();
        // 対応履歴のビルＩＤ
        String historyBillId = historyBO.getBillId();
        // 対応履歴の関連ファイル数
        int historyFilecnt = historyBO.getRelatedFileCnt();
        // 対応履歴のENGフラグ
        int historyEngFlg = historyBO.getEngineFlg();
        // 対応履歴の対応装置種別コード
        int historySotisbtCd = historyBO.getTaiouSotisbtCd();
        // 対応履歴の警報識別コード
        int historyKeihosibtCd = historyBO.getKeihoSibtCd();
        // 対応履歴の警報種別コード
        int historyKeihousbtCd = historyBO.getKeihousbtCd();
        // 対応履歴の警報内容コード
        int historyKeihouCd = historyBO.getKeihouCd();
        // 対応履歴の対応分類コード
        int historyTaioubunruiCd = historyBO.getTaioubunruiCd();
        // 対応履歴の診断グループ識別
        String historyShindanG = historyBO.getShindanG();

        //v2_2-50追加行
        int scHikitsugiFlg = resData.getScHikitugiFlg();

        // 対応履歴の運転情報マップ
        List historyRuninfoList = getRunStatusInfoList(resBO.getRunStatusMap(), historySotiId);

        // ①対応メニュー
        // 対応完了メニューアイテムの活性化
        setTaiouOverEnable(rowIdx, basicTaiouJyoutaiCd);
        // 再対応メニューアイテムの活性化
        setTaiouAgainEnable(rowIdx, basicTaiouJyoutaiCd);
        // アラームメニューアイテムの活性化
        setAramEnable(rowIdx, basicTaiouJyoutaiCd);
        // 故障カードメニューアイテムの活性化
        // v4-3-3 削除行
        //setFDCEnable(rowIdx, basicSotiId, basicJohokbnCd);
        // メーカ公開メニューアイテムの活性化
        setMakerOpenEnable(rowIdx, basicSotiId, basicTaiouJyoutaiCd, basicJohokbnCd);
        // 履歴追加（手入力）メニューアイテムの活性化
        setHistoryHandIntoEnable(rowIdx);
        // 履歴追加（イベント）メニューアイテムの活性化
        setHistoryEventEnable(rowIdx);
        // 履歴変更メニューアイテムの活性化
        setHistoryChgEnable(rowIdx, historyBO);
        // 履歴削除メニューアイテムの活性化
        setHistoryDelEnable(rowIdx, historyBO);
        // 関連ファイルメニューアイテムの活性化
        setRelatedFileEnable(rowIdx, historyFilecnt);
        //v2_2-50追加開始
        setScHikitsugiMenuItemEnable(rowIdx, basicTaiouJyoutaiCd, scHikitsugiFlg);

        // ②情報メニュー
        // 定間隔計測（設備）メニューアイテムの活性化
        setTtkskEquipEnable(rowIdx, historyBillId, historySotiId, basicJohokbnCd);
        // 定間隔計測（ビル）メニューアイテムの活性化
        //CWK2-0192PT 修正
        //setTkskBillEnable(rowIdx, historyBillId, historySotiId, basicJohokbnCd);
        setTkskBillEnable(rowIdx, historyBillId, basicJohokbnCd);
        // 定間隔計測（蓄電池）メニューアイテムの活性化
        //CWK2-0192PT 修正
        //setTkskCKDCEnable(rowIdx, historyBillId, historySotiId, basicJohokbnCd);
        setTkskCKDCEnable(rowIdx, historyBillId, basicJohokbnCd);
        // 定間隔計測（ＥＮＧ）メニューアイテムの活性化
        //CWK2-0192PT 修正
        //setTkskENGEnable(rowIdx, historyBillId, historySotiId, basicJohokbnCd);
        setTkskENGEnable(rowIdx, historyBillId, basicJohokbnCd);
        // イベントメニューアイテムの活性化
        setEventHistoryEnable(rowIdx);
        // v4-3-2追加開始
        // 代替ユニットメニューアイテムの活性化(IV-V1-2-1 故障対応サポート→代替ユニット)
        setTrblsupportEnable(rowIdx, basicSotiId);
        // v4-3-2追加終了
        // 運転状態メニューアイテムの活性化
        //CWK2-0192PT 修正
        //setRunjyoutaiEnable(rowIdx, historyRuninfoList, historySotiId, basicJohokbnCd);
        setRunjyoutaiEnable(rowIdx, historyRuninfoList, historyBillId, historySotiId, basicJohokbnCd);
        // 地図情報メニューアイテムの活性化
        setMapinfoEnable(rowIdx, basicBillId);
        // ビル情報メニューアイテムの活性化
        setBilinfoEnable(rowIdx, basicBillId);
        // 設備情報メニューアイテムの活性化
        //CWK2-0192PT 修正
        //setEquipmentinfoEnable(rowIdx, basicSotiId, basicJohokbnCd);
        setEquipmentinfoEnable(rowIdx, basicBillId, basicSotiId, basicJohokbnCd);
        //CWK2-0102SI4 修正開始
        //// 作業計画情報メニューアイテムの活性化
        //setSagyouPlaninfoEnable(rowIdx, basicSotiId);
        //// 周知連絡メニューアイテムの活性化
        //setSyuuchiRennrakuEnable(rowIdx, basicSotiId, basicBillId);
        // 作業計画情報メニューアイテムの活性化
        // III-V1-5-10 削除行
        //setSagyouPlaninfoEnable(rowIdx, basicBillId);
        // 周知連絡メニューアイテムの活性化
        setSyuuchiRennrakuEnable(rowIdx, basicBillId);
        //CWK2-0102SI4 修正終了
        // ＣＡＤ情報表示メニューアイテムの活性化
        setPCadEnable(rowIdx);
        // 災対機器情報メニューアイテムの活性化
        setSdMachineinfoEnable(rowIdx);
        // 警報マスク一覧メニューアイテムの活性化
        setWarnningMaskListEnable(rowIdx, basicBillId);

        // 通信異常詳細メニューアイテムの活性化
        setNewsErrorsyousaiEnable(rowIdx, historySotiId, basicJohokbnCd);
        // 受電形態情報メニューアイテムの活性化
        //CWK2-0192PT 修正
        //setTeidenninfoEnable(rowIdx, historyBillId);
        setTeidenninfoEnable(rowIdx, historyKeihousbtCd, historyBillId);
        // ＥＮＧ情報メニューアイテムの活性化
        setENGinfoEnable(rowIdx, historyBillId, historyEngFlg);
        // Ｂ系装置情報メニューアイテムの活性化
        setBMachineinfoEnable(rowIdx, historySotiId, historySotisbtCd, basicJohokbnCd);
        // マクロ警報情報メニューアイテムの活性化
        setMacroWarnninginfoEnable(rowIdx, historyKeihosibtCd, historyKeihousbtCd,
                historyKeihouCd, historyTaioubunruiCd);
        // 計測情報メニューアイテムの活性化
        List keisokuList = getKeisokuInfoList(resBO.getKeisokuMap(), historyBO.getTaiouRid());
        setKeisokuinfoEnable(rowIdx, keisokuList);
        // 診断情報メニューアイテムの活性化
        setMeasuredInfoEnable(rowIdx, historySotiId, historyShindanG, basicJohokbnCd);

        // ③連絡メニュー
        // お客様連絡先一覧（設備）メニューアイテムの活性化
        //CWK2-0192PT 修正
        //setCustContactlistOfEquipEnable(rowIdx, basicSotiId);
        setCustContactlistOfEquipEnable(rowIdx, basicSotiId, basicJohokbnCd);
        // お客様連絡先一覧（ビル）メニューアイテムの活性化
        setCustContactListOfBillEnable(rowIdx, basicBillId);
        // NTTFFE連絡先一覧メニューアイテムの活性化
        setNttFFEContactListEnable(rowIdx, basicBillId);
        // 電力会社連絡先一覧メニューアイテムの活性化
        setEpcContactListEnable(rowIdx, basicBillId);
        // メーカ連絡先一覧メニューアイテムの活性化
        //CWK2-0192PT 修正
        //setMakerContactListEnable(rowIdx, basicBillId, basicSotiId);
        setMakerContactListEnable(rowIdx, basicSotiId, basicJohokbnCd);
        // 連絡・配信メニューアイテムの活性化
        setRennrakuPostEnable(rowIdx);
        //CWK2-0141SP 追加開始
        // ＯＰＣ表示メニューアイテムの活性化
        setSupportOpcChangeOnEnable(rowIdx, resData.getOpcHyoujiFlg());
        // ＯＰＣ非表示メニューアイテムの活性化
        setSupportOpcChangeOffEnable(rowIdx, resData.getOpcHyoujiFlg());
        //CWK2-0141SP 追加終了
    }

    /**
     * <p>[概 要] 対応完了メニューアイテムの活性化制御を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param rowIdx 行番号
     * @param taiouJyoutaiCd 対応状態ＣＤ
     */
    private void setTaiouOverEnable(int rowIdx, int taiouJyoutaiCd) {
        // 対応完了でなければ、活性化
        menuItemEnable[rowIdx][TAIOU_OVER_ITEM] = (taiouJyoutaiCd != TaiouJyoutaiCdConstants.FIN);
    }

    /**
     * <p>[概 要] 再対応メニューアイテムの活性化制御を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param rowIdx 行番号
     * @param taiouJyoutaiCd 対応状態ＣＤ
     */
    private void setTaiouAgainEnable(int rowIdx, int taiouJyoutaiCd) {
        // 対応完了であれば、活性化
        menuItemEnable[rowIdx][TAIOU_AGAIN_ITEM] = (taiouJyoutaiCd == TaiouJyoutaiCdConstants.FIN);
    }

    //CWK2-0141SP 追加開始
    /**
     * <p>[概 要] ＯＰＣ表示メニューアイテムの活性化制御を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0141SP対応により追加。</p>
     * @param rowIdx 行番号
     * @param supportOpcFlg 対応表示区分
     */
    private void setSupportOpcChangeOnEnable(int rowIdx, int supportOpcFlg) {
        //v2_2-32変更開始
        // 対応完了であれば、活性化
        //menuItemEnable[rowIdx][SUPPORT_OPC_CHANGE_ON] = (supportOpcFlg == OpcHyoujiFlgConstants.HIHYOUJI);
        //ユーザ区分
        int userKbn = ClientCommonInfo.getInstance().getUserKbnCd();
        // 対応完了であれば、活性化
        menuItemEnable[rowIdx][SUPPORT_OPC_CHANGE_ON] = (
                (userKbn == UserDivCdConstants.REGULATION_TERMINAL_USER
                        || userKbn == UserDivCdConstants.MONITORING_TERMINAL_USER
                        || userKbn == UserDivCdConstants.CUSTOMER_MONITORING_TERMINAL_USER)
                        && (supportOpcFlg == OpcHyoujiFlgConstants.HIHYOUJI));
        //v2_2-32変更終了
    }
    //CWK2-0141SP 追加終了

    //CWK2-0141SP 追加開始
    /**
     * <p>[概 要] ＯＰＣ非表示メニューアイテムの活性化制御を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0141SP対応により追加。</p>
     * @param rowIdx 行番号
     * @param supportOpcFlg 対応表示区分
     */
    private void setSupportOpcChangeOffEnable(int rowIdx, int supportOpcFlg) {
        //v2_2-32変更開始
        //menuItemEnable[rowIdx][SUPPORT_OPC_CHANGE_OFF] = (supportOpcFlg == OpcHyoujiFlgConstants.HYOUJI);
        //ユーザ区分
        int userKbn = ClientCommonInfo.getInstance().getUserKbnCd();
        // 対応完了であれば、活性化
        menuItemEnable[rowIdx][SUPPORT_OPC_CHANGE_OFF] = (
                (userKbn == UserDivCdConstants.REGULATION_TERMINAL_USER
                        || userKbn == UserDivCdConstants.MONITORING_TERMINAL_USER
                        || userKbn == UserDivCdConstants.CUSTOMER_MONITORING_TERMINAL_USER)
                        && (supportOpcFlg == OpcHyoujiFlgConstants.HYOUJI));
        //v2_2-32変更終了
    }
    //CWK2-0141SP 追加終了

    /**
     * <p>[概 要] アラームメニューアイテムの活性化制御を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param rowIdx 行番号
     * @param taiouJyoutaiCd 対応状態ＣＤ
     */
    private void setAramEnable(int rowIdx,  int taiouJyoutaiCd) {
        // ユーザ区分
        int userKbn = ClientCommonInfo.getInstance().getUserKbnCd();
        // 統制措置端末ユーザ、または監視端末ユーザの場合のみ、アラーム画面表示できます。
        menuItemEnable[rowIdx][ARAM_ITEM] = ((userKbn == UserDivCdConstants.MONITORING_TERMINAL_USER
                || userKbn == UserDivCdConstants.REGULATION_TERMINAL_USER)
                && (taiouJyoutaiCd != TaiouJyoutaiCdConstants.FIN));
    }

    /**
     * <p>[概 要] 故障カードメニューアイテムの活性化制御を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2009/09/01 v4-3-3 削除。</p>
     * @param rowIdx 行番号
     * @param sotiId 装置ＩＤ
     * @param johokbnCd 情報区分コード
     */
    //private void setFDCEnable(int rowIdx, String sotiId, int johokbnCd) {
    //    // 対応完了でない、且つ装置ある
    //    menuItemEnable[rowIdx][FDC_ITEM] = (sotiId != null && sotiId.trim().length() > 0
    //                                && (johokbnCd == JohoKbnCdConstants.BL_MONITOR_ON
    //                                    || johokbnCd == JohoKbnCdConstants.EXBIZ_MONITOR_ON));
    //}

    /**
     * <p>[概 要] メーカ公開メニューアイテムの活性化制御を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param rowIdx 行番号
     * @param sotiId 装置ＩＤ
     * @param taiouJyoutaiCd 対応状態ＣＤ
     * @param johokbnCd 情報区分コード
     */
    private void setMakerOpenEnable(int rowIdx, String sotiId, int taiouJyoutaiCd, int johokbnCd) {
        // 対応完了でない、且つ装置ある
        menuItemEnable[rowIdx][MAKER_OPEN_ITEM] = (sotiId != null && sotiId.trim().length() > 0
                                    && taiouJyoutaiCd != TaiouJyoutaiCdConstants.FIN
                                    && (johokbnCd == JohoKbnCdConstants.BL_MONITOR_ON
                                        || johokbnCd == JohoKbnCdConstants.EXBIZ_MONITOR_ON));
    }

    /**
     * <p>[概 要] 履歴追加（手入力）メニューアイテムの活性化制御を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param rowIdx 行番号
     */
    private void setHistoryHandIntoEnable(int rowIdx) {
        menuItemEnable[rowIdx][HISTORY_HANDINTO_ITEM] = true;
    }

    /**
     * <p>[概 要] 履歴追加（イベント）メニューアイテムの活性化制御を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param rowIdx 行番号
     */
    private void setHistoryEventEnable(int rowIdx) {
        menuItemEnable[rowIdx][HISTORY_EVENT_ITEM] = true;
    }

    /**
     * <p>[概 要] 履歴変更メニューアイテムの活性化制御を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param rowIdx 行番号
     * @param historyBO 履歴情報
     */
    private void setHistoryChgEnable(int rowIdx, SupportHistoryOutputBO historyBO) {
        menuItemEnable[rowIdx][HISTORY_CHG_ITEM] = checkAuth(historyBO);
    }

    /**
     * <p>[概 要] 履歴削除メニューアイテムの活性化制御を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param rowIdx 行番号
     * @param historyBO 履歴情報
     */
    private void setHistoryDelEnable(int rowIdx, SupportHistoryOutputBO historyBO) {
        menuItemEnable[rowIdx][HISTORY_DEL_ITEM] = checkAuth(historyBO);
    }

    /**
     * <p>[概 要] 関連ファイルメニューアイテムの活性化制御を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param rowIdx 行番号
     * @param fillcnt 関連ファイル数
     */
    private void setRelatedFileEnable(int rowIdx, int fillcnt) {
        // 関連ファイルある
        menuItemEnable[rowIdx][RELATED_FILE_ITEM] = true;
    }

    /**
     * <p>[概 要] SC再引継ぎメニューアイテムの活性化制御を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] v2_2-50追加。</p>
     * @param rowIdx 行番号
     * @param taiouJyoutaiCd 対応状態ＣＤ
     * @param scHikitsugiFlg SC引継ぎ
     */
    private void setScHikitsugiMenuItemEnable(int rowIdx, int taiouJyoutaiCd,
            int scHikitsugiFlg) {
        //ユーザ区分
        int userKbn = ClientCommonInfo.getInstance().getUserKbnCd();
        //監視端末、統制措置者端末および、お客様監視端末の対応情報詳細表示画面において、
        //対応基本情報が対応状態「対応前」「対応中」及び、ＳＣ引継ぎ状態「引継ぎ済」の場合
        menuItemEnable[rowIdx][SC_HIKITSUGI_ITEM] = (
                (userKbn == UserDivCdConstants.REGULATION_TERMINAL_USER
                || userKbn == UserDivCdConstants.MONITORING_TERMINAL_USER
                || userKbn == UserDivCdConstants.CUSTOMER_MONITORING_TERMINAL_USER)
                && scHikitsugiFlg == SC_HIKITSUGIZUMI
                && (taiouJyoutaiCd == TaiouJyoutaiCdConstants.EXECUTING
                || taiouJyoutaiCd == TaiouJyoutaiCdConstants.YET));
    }

    /**
     * <p>[概 要] 定間隔計測（設備）メニューアイテムの活性化制御を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param rowIdx 行番号
     * @param billId ビルＩＤ
     * @param sotiId 装置ＩＤ
     * @param johokbnCd 情報区分コード
     */
    private void setTtkskEquipEnable(int rowIdx, String billId, String sotiId, int johokbnCd) {
        // 装置ある、且つビルある
        menuItemEnable[rowIdx][TTKSK_EQUIP_ITEM] = (billId != null && billId.trim().length() > 0
                && sotiId != null && sotiId.trim().length() > 0
                && (johokbnCd == JohoKbnCdConstants.BL_MONITOR_ON
                        || johokbnCd == JohoKbnCdConstants.EXBIZ_MONITOR_ON));
    }

    /**
     * <p>[概 要] 定間隔計測（ビル）メニューアイテムの活性化制御を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param rowIdx 行番号
     * @param billId ビルＩＤ
     * @param johokbnCd 情報区分コード
     */
    //CWK2-0192PT 修正開始
    //private void setTkskBillEnable(int rowIdx, String billId, String sotiId, int johokbnCd) {
    //    // ビルある
    //    menuItemEnable[rowIdx][TKSK_BILL_ITEM] = (billId != null && billId.trim().length() > 0
    //            && (johokbnCd == JohoKbnCdConstants.BL_MONITOR_ON
    //                    || johokbnCd == JohoKbnCdConstants.EXBIZ_MONITOR_ON));
    //}
    private void setTkskBillEnable(int rowIdx, String billId, int johokbnCd) {
        // ビルある
        menuItemEnable[rowIdx][TKSK_BILL_ITEM] = (billId != null && billId.trim().length() > 0);
    }
    //CWK2-0192PT 修正終了

    /**
     * <p>[概 要] 定間隔計測（蓄電池）メニューアイテムの活性化制御を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param rowIdx 行番号
     * @param billId ビルＩＤ
     * @param johokbnCd 情報区分コード
     */
    //CWK2-0192PT 修正開始
    //private void setTkskCKDCEnable(int rowIdx, String billId, String sotiId, int johokbnCd) {
    //    // ビルある
    //    menuItemEnable[rowIdx][TKSK_CKDC_ITEM] = (billId != null && billId.trim().length() > 0
    //            && (johokbnCd == JohoKbnCdConstants.BL_MONITOR_ON
    //                    || johokbnCd == JohoKbnCdConstants.EXBIZ_MONITOR_ON));
    //}
    private void setTkskCKDCEnable(int rowIdx, String billId, int johokbnCd) {
        // ビルある
        menuItemEnable[rowIdx][TKSK_CKDC_ITEM] = (billId != null && billId.trim().length() > 0);
    }
    //CWK2-0192PT 修正終了

    /**
     * <p>[概 要] 定間隔計測（ＥＮＧ）メニューアイテムの活性化制御を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param rowIdx 行番号
     * @param billId ビルＩＤ
     * @param johokbnCd 情報区分コード
     */
    //CWK2-0192PT 修正開始
    //private void setTkskENGEnable(int rowIdx, String billId, String sotiId, int johokbnCd) {
    //    // ビルある
    //    menuItemEnable[rowIdx][TKSK_ENG_ITEM] = (billId != null && billId.trim().length() > 0
    //            && (johokbnCd == JohoKbnCdConstants.BL_MONITOR_ON
    //                    || johokbnCd == JohoKbnCdConstants.EXBIZ_MONITOR_ON));
    //}
    private void setTkskENGEnable(int rowIdx, String billId, int johokbnCd) {
        // ビルある
        menuItemEnable[rowIdx][TKSK_ENG_ITEM] = (billId != null && billId.trim().length() > 0);
    }
    //CWK2-0192PT 修正終了

    /**
     * <p>[概 要] イベントメニューアイテムの活性化制御を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param rowIdx 行番号
     */
    private void setEventHistoryEnable(int rowIdx) {
        menuItemEnable[rowIdx][EVENT_HISTORY_ITEM] = true;
    }

    /**
     * <p>[概 要] 代替ユニット検索メニューアイテムの活性化制御を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2009/08/19 v4-3-2 追加</p>
     * @param rowIdx 行番号
     * @param sotiId 監視装置ＩＤ
     */
    private void setTrblsupportEnable(int rowIdx, String sotiId) {
        // 監視装置ＩＤあるかどうか
        menuItemEnable[rowIdx][TRBL_SUPPORT_ITEM]
                                    = (sotiId != null && sotiId.trim().length() > 0);
    }

    /**
     * <p>[概 要] 運転状態メニューアイテムの活性化制御を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param rowIdx 行番号
     * @param runInfoList 運転情報
     * @param billId ビルＩＤ
     * @param sotiId 装置ＩＤ
     * @param johokbnCd 情報区分コード
     */
    //CWK2-0192PT 修正
    //private void setRunjyoutaiEnable(int rowIdx, List runInfoList, String sotiId, int johokbnCd) {
    private void setRunjyoutaiEnable(int rowIdx, List runInfoList, String billId, String sotiId, int johokbnCd) {
        // 運転情報あるかどうか
        menuItemEnable[rowIdx][RUN_JYOUTAI_ITEM]
                                    = (runInfoList != null && runInfoList.size() > 0
                                        && billId != null && billId.trim().length() > 0
                                        && sotiId != null && sotiId.trim().length() > 0
                                        && (johokbnCd == JohoKbnCdConstants.BL_MONITOR_ON
                                            || johokbnCd == JohoKbnCdConstants.EXBIZ_MONITOR_ON));
    }

    /**
     * <p>[概 要] 地図情報メニューアイテムの活性化制御を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param billId ビルＩＤ
     * @param rowIdx 行番号
     */
    private void setMapinfoEnable(int rowIdx, String billId) {
        // II-V1-5-7 変更開始
        // 地図システム起動可能かどうかを設定
        //menuItemEnable[rowIdx][MAP_INFO_ITEM] = ClientCommonInfo.getInstance().isMapSystemFlag()
        //                                && billId != null && billId.trim().length() > 0;
        menuItemEnable[rowIdx][MAP_INFO_ITEM] = billId != null && billId.trim().length() > 0;
        // II-V1-5-7 変更終了
    }

    /**
     * <p>[概 要] ビル情報メニューアイテムの活性化制御を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param rowIdx 行番号
     * @param billId ビルＩＤ
     */
    private void setBilinfoEnable(int rowIdx, String billId) {
        // ビルＩＤ、県域支店ＣＤあるかどうか
        menuItemEnable[rowIdx][BIL_INFO_ITEM] = (billId != null && billId.trim().length() > 0);
    }

    /**
     * <p>[概 要] 設備情報メニューアイテムの活性化制御を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param rowIdx 行番号
     * @param billId ビルＩＤ
     * @param sotiId 装置ＩＤ
     * @param johokbnCd 情報区分コード
     */
    //CWK2-0192PT 修正開始
    //private void setEquipmentinfoEnable(int rowIdx, String sotiId, int johokbnCd) {
    //    // 装置ＩＤあるかどうか
    //    menuItemEnable[rowIdx][EQUIPMENT_INFO_ITEM] = sotiId != null && sotiId.trim().length() > 0
    //                    && (johokbnCd == JohoKbnCdConstants.BL_MONITOR_ON
    //                        || johokbnCd == JohoKbnCdConstants.EXBIZ_MONITOR_ON);
    //}
    private void setEquipmentinfoEnable(int rowIdx, String billId, String sotiId, int johokbnCd) {
        // 装置ＩＤあるかどうか
        menuItemEnable[rowIdx][EQUIPMENT_INFO_ITEM] = billId != null && billId.trim().length() > 0
                        && sotiId != null && sotiId.trim().length() > 0
                        && (johokbnCd == JohoKbnCdConstants.BL_MONITOR_ON
                            || johokbnCd == JohoKbnCdConstants.EXBIZ_MONITOR_ON);
    }
    //CWK2-0192PT 修正終了

    /**
     * <p>[概 要] 作業計画情報メニューアイテムの活性化制御を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/05/26 III-V1-5-10 削除</p>
     * @param rowIdx 行番号
     * @param billId ビルＩＤ
     */
    //private void setSagyouPlaninfoEnable(int rowIdx, String billId) {
    //    // ビルＩＤあるかどうか
    //    menuItemEnable[rowIdx][SAGYOUPLAN_INFO_ITEM] = (billId != null && billId.trim().length() > 0);
    //}

    /**
     * <p>[概 要] 周知連絡メニューアイテムの活性化制御を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param rowIdx 行番号
     * @param billId ビルＩＤ
     */
    //CWK2-0102SI4 修正開始
    //private void setSyuuchiRennrakuEnable(int rowIdx, String sotiId, String billId) {
    //    // ビルＩＤ、県域支店ＣＤ、装置ＩＤあるかどうか
    //    menuItemEnable[rowIdx][SYUUCHI_RENNRAKU_ITEM] = (billId != null && billId.trim().length() > 0
    //                            && sotiId != null && sotiId.trim().length() > 0);
    //}
    private void setSyuuchiRennrakuEnable(int rowIdx, String billId) {
        // ビルＩＤあるかどうか
        menuItemEnable[rowIdx][SYUUCHI_RENNRAKU_ITEM] = (billId != null && billId.trim().length() > 0);
    }
    //CWK2-0102SI4 修正終了

    /**
     * <p>[概 要] 図面管理メニューアイテムの活性化制御を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param rowIdx 行番号
     */
    private void setPCadEnable(int rowIdx) {
        menuItemEnable[rowIdx][PCAD_ITEM] = true;
    }

    /**
     * <p>[概 要] 災対機器情報メニューアイテムの活性化制御を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param rowIdx 行番号
     */
    private void setSdMachineinfoEnable(int rowIdx) {
        // 県域支店ＣＤあるかどうか
        menuItemEnable[rowIdx][SD_MACHINE_INFO_ITEM] = true;
    }

    /**
     * <p>[概 要] 警報マスク一覧メニューアイテムの活性化制御を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param rowIdx 行番号
     * @param billId ビルＩＤ
     */
    private void setWarnningMaskListEnable(int rowIdx, String billId) {
        // ビルＩＤ、県域支店ＣＤあるかどうか
        menuItemEnable[rowIdx][WARNNING_MASKLIST_ITEM] = (billId != null && billId.trim().length() > 0);
    }

    /**
     * <p>[概 要] 通信異常詳細メニューアイテムの活性化制御を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param rowIdx 行番号
     * @param sotiId 装置ＩＤ
     * @param johokbnCd 情報区分ＣＤ
     */
    private void setNewsErrorsyousaiEnable(int rowIdx, String sotiId, int johokbnCd) {
        // 装置ＩＤある、且つ対応区分は復旧・発生
        menuItemEnable[rowIdx][NEWSERROR_SYOUSAI_ITEM] = (sotiId != null && sotiId.trim().length() > 0
                                && (johokbnCd == JohoKbnCdConstants.BL_MONITOR_ON
                                        || johokbnCd == JohoKbnCdConstants.EXBIZ_MONITOR_ON));
    }

    /**
     * <p>[概 要] 受電形態情報メニューアイテムの活性化制御を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param rowIdx 行番号
     * @param keihouSbtCd 警報種別ＣＤ
     * @param billId ビルＩＤ
     */
    //CWK2-0192PT 修正開始
    //private void setTeidenninfoEnable(int rowIdx, String billId) {
    //    // ビルＩＤある、且つ警報種別が停電である
    //    menuItemEnable[rowIdx][TEIDENN_INFO_ITEM] = (billId != null && billId.trim().length() > 0);
    //}
    private void setTeidenninfoEnable(int rowIdx, int keihouSbtCd, String billId) {
        //v2_2-05変更開始
        // ビルＩＤある、且つ警報種別が停電である
        //menuItemEnable[rowIdx][TEIDENN_INFO_ITEM] = (billId != null && billId.trim().length() > 0
        //                        && keihouSbtCd != NullValueConstants.INT_NULL
        //                        && keihouSbtCd == KeihouSbtCdConstants.POWER_FAILURE);
        //ビルIDが存在する場合
        menuItemEnable[rowIdx][TEIDENN_INFO_ITEM] = (billId != null && billId.trim().length() > 0);
        //v2_2-05変更終了
    }
    //CWK2-0192PT 修正終了

    /**
     * <p>[概 要] ＥＮＧ情報メニューアイテムの活性化制御を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param rowIdx 行番号
     * @param billId ビルＩＤ
     * @param engFlg ＥＮＧフラグ
     */
    private void setENGinfoEnable(int rowIdx, String billId, int engFlg) {
        // ビルＩＤある、且つＥＮＧフラグは有または共有
        menuItemEnable[rowIdx][ENG_INFO_ITEM] = (billId != null && billId.trim().length() > 0
                                && (engFlg == EngineFlgConstants.EXIST_COMMON
                                        || engFlg == EngineFlgConstants.EXIST));
    }

    /**
     * <p>[概 要] Ｂ系装置情報メニューアイテムの活性化制御を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param rowIdx 行番号
     * @param sotiId 装置ＩＤ
     * @param sotisbtCd 装置種別ＣＤ
     * @param johokbnCd 情報区分ＣＤ
     */
    private void setBMachineinfoEnable(int rowIdx, String sotiId, int sotisbtCd, int johokbnCd) {
        // 装置ＩＤある、且つ装置種別が簡易ＲＥである
        menuItemEnable[rowIdx][B_MACHINE_INFO_ITEM] = (sotiId != null && sotiId.trim().length() > 0
                                && sotisbtCd == TaiouSotiSbtCdConstants.E_KANNIRE
                                && (johokbnCd == JohoKbnCdConstants.BL_MONITOR_ON
                                        || johokbnCd == JohoKbnCdConstants.EXBIZ_MONITOR_ON));
    }

    /**
     * <p>[概 要] マクロ警報情報メニューアイテムの活性化制御を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param rowIdx 行番号
     * @param keihosibtCd 警報識別ＣＤ
     * @param keihousbtCd 警報種別ＣＤ
     * @param keihouCd 警報内容ＣＤ
     * @param taioubunruiCd 対応分類ＣＤ
     */
    private void setMacroWarnninginfoEnable(int rowIdx, int keihosibtCd,
            int keihousbtCd, int keihouCd, int taioubunruiCd) {
        // 警報識別がマクロである
        menuItemEnable[rowIdx][MACRO_WARNNING_INFO_ITEM] = (keihosibtCd == KeihoSibtCdConstants.MACRO
                    && keihousbtCd != NullValueConstants.INT_NULL
                    && keihouCd != NullValueConstants.INT_NULL
                    && taioubunruiCd != NullValueConstants.INT_NULL);
    }

    /**
     * <p>[概 要] 計測情報メニューアイテムの活性化制御を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param rowIdx 行番号
     * @param keisokuList 計測情報リスト
     */
    private void setKeisokuinfoEnable(int rowIdx, List keisokuList) {
        // 計測情報がある
        menuItemEnable[rowIdx][KEISOKU_INFO_ITEM] = (keisokuList != null && keisokuList.size() > 0);
    }

    /**
     * <p>[概 要] 診断情報メニューアイテムの活性化制御を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param rowIdx 行番号
     * @param sotiId 装置ＩＤ
     * @param shindanG 診断グループ識別
     * @param johokbnCd 情報区分ＣＤ
     */
    private void setMeasuredInfoEnable(int rowIdx, String sotiId, String shindanG, int johokbnCd) {
        // 装置ＩＤ、且つ診断グループ識別ある
        menuItemEnable[rowIdx][MEASURED_INFO_ITEM] = (shindanG != null && shindanG.trim().length() > 0
                                    && sotiId != null && sotiId.trim().length() > 0
                                    && (johokbnCd == JohoKbnCdConstants.BL_MONITOR_ON
                                            || johokbnCd == JohoKbnCdConstants.EXBIZ_MONITOR_ON));
    }

    /**
     * <p>[概 要] お客様連絡先一覧（設備）メニューアイテムの活性化制御を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param rowIdx 行番号
     * @param sotiId 装置ＩＤ
     * @param johokbnCd 情報区分ＣＤ
     */
    //CWK2-0192PT 修正開始
    //private void setCustContactlistOfEquipEnable(int rowIdx, String sotiId) {
    //    // 装置ＩＤがある
    //    menuItemEnable[rowIdx][CUSTCONTACTLIST_OFEQUIP_ITEM] = (sotiId != null && sotiId.trim().length() > 0);
    //}
    private void setCustContactlistOfEquipEnable(int rowIdx, String sotiId, int johokbnCd) {
        // 装置ＩＤがある
        menuItemEnable[rowIdx][CUSTCONTACTLIST_OFEQUIP_ITEM] = (sotiId != null && sotiId.trim().length() > 0
                                    && (johokbnCd == JohoKbnCdConstants.BL_MONITOR_ON
                                            || johokbnCd == JohoKbnCdConstants.EXBIZ_MONITOR_ON));
    }
    //CWK2-0192PT 修正終了

    /**
     * <p>[概 要] お客様連絡先一覧（ビル）メニューアイテムの活性化制御を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param rowIdx 行番号
     * @param billId ビルＩＤ
     */
    private void setCustContactListOfBillEnable(int rowIdx, String billId) {
        // ビルＩＤがある
        menuItemEnable[rowIdx][CUSTCONTACTLIST_OFBILL_ITEM] = (billId != null && billId.trim().length() > 0);
    }

    /**
     * <p>[概 要] NTTFFE連絡先一覧メニューアイテムの活性化制御を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param rowIdx 行番号
     * @param billId ビルＩＤ
     */
    private void setNttFFEContactListEnable(int rowIdx, String billId) {
        // ビルＩＤがある
        menuItemEnable[rowIdx][NTTFFE_CONTACTLIST_ITEM] = (billId != null && billId.trim().length() > 0);
    }

    /**
     * <p>[概 要] 電力会社連絡先一覧メニューアイテムの活性化制御を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param rowIdx 行番号
     * @param billId ビルＩＤ
     */
    private void setEpcContactListEnable(int rowIdx, String billId) {
        // ビルＩＤがある
        //CWK2-0192PT 修正
        //menuItemEnable[rowIdx][EPC_CONTACTLIST_ITEM] = true;
        menuItemEnable[rowIdx][EPC_CONTACTLIST_ITEM] = (billId != null && billId.trim().length() > 0);
    }

    /**
     * <p>[概 要] メーカ連絡先一覧メニューアイテムの活性化制御を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param rowIdx 行番号
     * @param sotiId 装置ＩＤ
     * @param johokbnCd 情報区分ＣＤ
     */
    //CWK2-0192PT 修正開始
    //private void setMakerContactListEnable(int rowIdx, String billId, String sotiId) {
    //    // ビルＩＤがある、且つ装置ＩＤがある
    //    menuItemEnable[rowIdx][MAKER_CONTACTLIST_ITEM] = (sotiId != null && sotiId.trim().length() > 0);
    //}
    private void setMakerContactListEnable(int rowIdx, String sotiId, int johokbnCd) {
        // 装置ＩＤがある
        menuItemEnable[rowIdx][MAKER_CONTACTLIST_ITEM] = (sotiId != null && sotiId.trim().length() > 0
                                    && (johokbnCd == JohoKbnCdConstants.BL_MONITOR_ON
                                            || johokbnCd == JohoKbnCdConstants.EXBIZ_MONITOR_ON));
    }
    //CWK2-0192PT 修正終了

    /**
     * <p>[概 要] 連絡・配信メニューアイテムの活性化制御を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param rowIdx 行番号
     */
    private void setRennrakuPostEnable(int rowIdx) {
        // 常に活性化
        menuItemEnable[rowIdx][RENNRAKU_POST_ITEM] = true;
    }

    /**
     * <p>[概 要] メニューアイテムの活性化制御を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void setMenuItemsEnableByBasic() {
        // パラメータの取得
        // 対応基本の装置ＩＤ
        String basicSotiId = resData.getSotiId();
        // 対応基本のビルＩＤ
        String basicBillId = resData.getBillId();
        // 対応基本の対応状態
        int basicTaiouJyoutaiCd = resData.getTaiouJyoutai();
        // 情報区分ＣＤ
        int basicJohokbnCd = resData.getJohokbnCd();

        // 対応基本のENGフラグ
        int basicEngFlg = resData.getEngineFlg();
        // 対応基本の対応装置種別コード
        int basicSotisbtCd = resData.getTaiouSotisbtCd();
        // 対応基本の警報識別コード
        int basicKeihosibtCd = resData.getKeihoSibtCd();

        // 対応基本の警報種別コード
        int basicKeihousbtCd = resData.getKeihousbtCd();
        // 対応基本の警報内容コード
        int basicKeihouCd = resData.getKeihouCd();
        // 対応基本の対応分類コード
        int basicTaioubunruiCd = resData.getTaioubunruiCd();

        //v2_2-50追加行
        int scHikitsugiFlg = resData.getScHikitugiFlg();

        // 運転情報マップ
        List runinfoList = getRunStatusInfoList(resBO.getRunStatusMap(), basicSotiId);

        // ①対応メニュー
        // 対応完了メニューアイテムの活性化
        setTaiouOverEnable(0, basicTaiouJyoutaiCd);
        // 再対応メニューアイテムの活性化
        setTaiouAgainEnable(0, basicTaiouJyoutaiCd);
        // アラームメニューアイテムの活性化
        setAramEnable(0, basicTaiouJyoutaiCd);
        // 故障カードメニューアイテムの活性化
        // v4-3-3 削除
        //setFDCEnable(0, basicSotiId, basicJohokbnCd);
        // メーカ公開メニューアイテムの活性化
        setMakerOpenEnable(0, basicSotiId, basicTaiouJyoutaiCd, basicJohokbnCd);
        // 履歴追加（手入力）メニューアイテムの活性化
        setHistoryHandIntoEnable(0);
        // 履歴追加（イベント）メニューアイテムの活性化
        setHistoryEventEnable(0);
        // 履歴変更メニューアイテムの活性化

        // 履歴変更メニューアイテムの活性化

        // 関連ファイルメニューアイテムの活性化

        //v2_2-50追加開始
        setScHikitsugiMenuItemEnable(0, basicTaiouJyoutaiCd, scHikitsugiFlg);

        // ②情報メニュー
        // 定間隔計測（設備）メニューアイテムの活性化
        setTtkskEquipEnable(0, basicBillId, basicSotiId, basicJohokbnCd);
        // 定間隔計測（ビル）メニューアイテムの活性化
        //CWK2-0192PT 修正
        //setTkskBillEnable(0, basicBillId, basicSotiId, basicJohokbnCd);
        setTkskBillEnable(0, basicBillId, basicJohokbnCd);
        // 定間隔計測（蓄電池）メニューアイテムの活性化
        //CWK2-0192PT 修正
        //setTkskCKDCEnable(0, basicBillId, basicSotiId, basicJohokbnCd);
        setTkskCKDCEnable(0, basicBillId, basicJohokbnCd);
        // 定間隔計測（ＥＮＧ）メニューアイテムの活性化
        //CWK2-0192PT 修正
        //setTkskENGEnable(0, basicBillId, basicSotiId, basicJohokbnCd);
        setTkskENGEnable(0, basicBillId, basicJohokbnCd);
        // イベントメニューアイテムの活性化
        setEventHistoryEnable(0);
        // v4-3-2追加開始
        // 代替ユニット検索メニューアイテムの活性化代替ユニット(IV-V1-2-1 故障対応サポート→代替ユニット)
        setTrblsupportEnable(0, basicSotiId);
        // v4-3-2追加終了
        // 運転状態メニューアイテムの活性化
        //CWK2-0192PT 修正
        //setRunjyoutaiEnable(0, runinfoList, basicSotiId, basicJohokbnCd);
        setRunjyoutaiEnable(0, runinfoList, basicBillId, basicSotiId, basicJohokbnCd);
        // 地図情報メニューアイテムの活性化
        setMapinfoEnable(0, basicBillId);
        // ビル情報メニューアイテムの活性化
        setBilinfoEnable(0, basicBillId);
        // 設備情報メニューアイテムの活性化
        //CWK2-0192PT 修正
        //setEquipmentinfoEnable(0, basicSotiId, basicJohokbnCd);
        setEquipmentinfoEnable(0, basicBillId, basicSotiId, basicJohokbnCd);
        // 作業計画情報メニューアイテムの活性化
        //CWK2-0102SI4 修正
        //setSagyouPlaninfoEnable(0, basicSotiId);
        // III-V1-5-10 削除行
        //setSagyouPlaninfoEnable(0, basicBillId);
        // 周知連絡メニューアイテムの活性化
        //CWK2-0102SI4 修正
        //setSyuuchiRennrakuEnable(0, basicSotiId, basicBillId);
        setSyuuchiRennrakuEnable(0, basicBillId);
        // ＣＡＤ情報表示メニューアイテムの活性化
        setPCadEnable(0);
        // 災対機器情報メニューアイテムの活性化
        setSdMachineinfoEnable(0);
        // 警報マスク一覧メニューアイテムの活性化
        setWarnningMaskListEnable(0, basicBillId);

        // 通信異常詳細メニューアイテムの活性化
        setNewsErrorsyousaiEnable(0, basicSotiId, basicJohokbnCd);
        // 受電形態情報メニューアイテムの活性化
        //CWK2-0192PT 修正
        //setTeidenninfoEnable(0, basicBillId);
        setTeidenninfoEnable(0, basicKeihousbtCd, basicBillId);
        // ＥＮＧ情報メニューアイテムの活性化
        setENGinfoEnable(0, basicBillId, basicEngFlg);
        // Ｂ系装置情報メニューアイテムの活性化
        setBMachineinfoEnable(0, basicSotiId, basicSotisbtCd, basicJohokbnCd);
        // マクロ警報情報メニューアイテムの活性化
        setMacroWarnninginfoEnable(0, basicKeihosibtCd, basicKeihousbtCd,
                basicKeihouCd, basicTaioubunruiCd);
        // 計測情報メニューアイテムの活性化

        // 診断情報メニューアイテムの活性化

        // ③連絡メニュー
        // お客様連絡先一覧（設備）メニューアイテムの活性化
        //CWK2-0192PT 修正
        //setCustContactlistOfEquipEnable(0, basicSotiId);
        setCustContactlistOfEquipEnable(0, basicSotiId, basicJohokbnCd);
        // お客様連絡先一覧（ビル）メニューアイテムの活性化
        setCustContactListOfBillEnable(0, basicBillId);
        // NTTFFE連絡先一覧メニューアイテムの活性化
        setNttFFEContactListEnable(0, basicBillId);
        // 電力会社連絡先一覧メニューアイテムの活性化
        setEpcContactListEnable(0, basicBillId);
        // メーカ連絡先一覧メニューアイテムの活性化
        //CWK2-0192PT 修正
        //setMakerContactListEnable(0, basicBillId, basicSotiId);
        setMakerContactListEnable(0, basicSotiId, basicJohokbnCd);
        // 連絡・配信メニューアイテムの活性化
        setRennrakuPostEnable(0);
        //CWK2-0141SP 追加開始
        // ＯＰＣ表示メニューアイテムの活性化
        setSupportOpcChangeOnEnable(0, resData.getOpcHyoujiFlg());
        // ＯＰＣ非表示メニューアイテムの活性化
        setSupportOpcChangeOffEnable(0, resData.getOpcHyoujiFlg());
        //CWK2-0141SP 追加終了
    }

    /**
     * <p>[概 要] メニューアイテムの活性化制御を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void setMenuItemsEnableStatus() {
        // 選択された対応履歴件数
        int cnt = getSelectedCount();
        int rowIdx = getSelectedRowIndex();

        // 対応完了
        taiouOverMenuItem.setEnabled(menuItemEnable[0][TAIOU_OVER_ITEM]);
        // 再対応
        taiouAgianMenuItem.setEnabled(menuItemEnable[0][TAIOU_AGAIN_ITEM]);
        //CWK2-0141SP 追加開始
        supportOpcChangeOnMenuItem.setEnabled(menuItemEnable[0][SUPPORT_OPC_CHANGE_ON]);
        supportOpcChangeOffMenuItem.setEnabled(menuItemEnable[0][SUPPORT_OPC_CHANGE_OFF]);
        //CWK2-0141SP 追加終了
        //CW32-0503SI 削除開始
        // アラーム
        //aramMenuItem.setEnabled(menuItemEnable[0][ARAM_ITEM]);
        //CW32-0503SI 削除終了
        // ＦＤＣ
        // v4-3-3 削除行
        //fDCMenuItem.setEnabled(menuItemEnable[0][FDC_ITEM]);
        // メーカ公開
        // IV-V1-2-1 削除行
        //makerOpenMenuItem.setEnabled(menuItemEnable[0][MAKER_OPEN_ITEM]);
        // 履歴追加（手入力）
        // 履歴追加（イベント）
        // 履歴変更
        // CWK2-0149 SP 修正開始
//        if (cnt > 0) {
//            boolean isChgEnable = true;
//            boolean isDelEnable = true;
//            // 複数件対応
//            boolean[] idx = getSelectedIndex();
//            for (int i = 0; i < idx.length; i++) {
//                if (idx[i]) {
//                    isChgEnable = isChgEnable && menuItemEnable[i + 1][HISTORY_CHG_ITEM];
//                    isDelEnable = isDelEnable && menuItemEnable[i + 1][HISTORY_DEL_ITEM];
//                }
//            }
//            // 履歴変更
//            historyChgMenuItem.setEnabled(isChgEnable);
//            // 履歴削除
//            historyDelMenuItem.setEnabled(isDelEnable);
//        } else {
//            historyChgMenuItem.setEnabled(false);
//            historyDelMenuItem.setEnabled(false);
//        }
        if (cnt > 0) {
            boolean isDelEnable = true;
            // 複数件対応
            boolean[] idx = getSelectedIndex();
            for (int i = 0; i < idx.length; i++) {
                if (idx[i]) {
                    isDelEnable = isDelEnable && menuItemEnable[i + 1][HISTORY_DEL_ITEM];
                }
            }
            // 履歴削除
            historyDelMenuItem.setEnabled(isDelEnable);
        } else {
            historyDelMenuItem.setEnabled(false);
        }
        // 履歴変更
        historyChgMenuItem.setEnabled((cnt == 1) && menuItemEnable[rowIdx + 1][HISTORY_CHG_ITEM]);
        // CWK2-0149 SP 修正終了
        // 関連ファイル
        relatedFileMenuItem.setEnabled((cnt == 1) && menuItemEnable[rowIdx + 1][RELATED_FILE_ITEM]);
        //v2_2-50追加開始
        //SC再引継ぎ
        scHikitsugiMenuItem.setEnabled(menuItemEnable[0][SC_HIKITSUGI_ITEM]);
        //v2_2-50追加終了

        // 複数件対応
        // CWK2-0149 SP 修正開始
//        boolean[] idx = getSelectedIndex();
//        boolean isTkskEquip = true;
//        boolean isTkskBill = true;
//        boolean isTkskCkdc = true;
//        boolean isTkskEng = true;
//        if (cnt > 0) {
//            for (int i = 0; i < idx.length; i++) {
//                if (idx[i]) {
//                    isTkskEquip = isTkskEquip && menuItemEnable[i + 1][TTKSK_EQUIP_ITEM];
//                    isTkskBill  = isTkskBill  && menuItemEnable[i + 1][TKSK_BILL_ITEM];
//                    isTkskCkdc  = isTkskCkdc  && menuItemEnable[i + 1][TKSK_CKDC_ITEM];
//                    isTkskEng   = isTkskEng   && menuItemEnable[i + 1][TKSK_ENG_ITEM];
//                }
//            }
//        } else {
//            isTkskEquip = menuItemEnable[0][TTKSK_EQUIP_ITEM];
//            isTkskBill  = menuItemEnable[0][TKSK_BILL_ITEM];
//            isTkskCkdc  = menuItemEnable[0][TKSK_CKDC_ITEM];
//            isTkskEng   = menuItemEnable[0][TKSK_ENG_ITEM];
//        }
//        // 定間隔計測（設備）
//        tkskEquipmentMenuItem.setEnabled(isTkskEquip);
//        // 定間隔計測（ビル）
//        tkskBilMenuItem.setEnabled(isTkskBill);
//        // 定間隔計測（蓄電池）
//        tkskCKDCMenuItem.setEnabled(isTkskCkdc);
//        // 定間隔計測（ＥＮＧ）
//        tkskENGMenuItem.setEnabled(isTkskEng);
        tkskEquipmentMenuItem.setEnabled((cnt == 1 && menuItemEnable[rowIdx + 1][TTKSK_EQUIP_ITEM])
                || (cnt == 0 && menuItemEnable[0][TTKSK_EQUIP_ITEM]));
        tkskBilMenuItem.setEnabled((cnt == 1 && menuItemEnable[rowIdx + 1][TKSK_BILL_ITEM])
                || (cnt == 0 && menuItemEnable[0][TKSK_BILL_ITEM]));
        tkskCKDCMenuItem.setEnabled((cnt == 1 && menuItemEnable[rowIdx + 1][TKSK_CKDC_ITEM])
                || (cnt == 0 && menuItemEnable[0][TKSK_CKDC_ITEM]));
        tkskENGMenuItem.setEnabled((cnt == 1 && menuItemEnable[rowIdx + 1][TKSK_ENG_ITEM])
                || (cnt == 0 && menuItemEnable[0][TKSK_ENG_ITEM]));
        // CWK2-0149 SP 修正終了

        // イベント履歴
        eventHistoryMenuItem.setEnabled(menuItemEnable[0][EVENT_HISTORY_ITEM]);
        // v4-3-2追加開始
        // 代替ユニット検索サポート(IV-V1-2-1 故障対応サポート→代替ユニットサポート)
        trblSupportMenuItem.setEnabled(menuItemEnable[0][TRBL_SUPPORT_ITEM]);
        // v4-3-2追加終了
        // 運転状態
        runjyoutaiMenuItem.setEnabled((cnt == 1 && menuItemEnable[rowIdx + 1][RUN_JYOUTAI_ITEM])
                                || (cnt == 0 && menuItemEnable[0][RUN_JYOUTAI_ITEM]));
        // 地図システム起動可能かどうかを設定
        mapinfoMenuItem.setEnabled(menuItemEnable[0][MAP_INFO_ITEM]);
        // ビル情報
        bilinfoMenuItem.setEnabled(menuItemEnable[0][BIL_INFO_ITEM]);
        // 設備情報
        equipmentinfoMenuItem.setEnabled(menuItemEnable[0][EQUIPMENT_INFO_ITEM]);
        // 作業計画情報
        // III-V1-5-10 削除行
        //sagyouPlaninfoMenuItem.setEnabled(menuItemEnable[0][SAGYOUPLAN_INFO_ITEM]);
        // 周知連絡
        // IV-V1-2-1 削除行
        //syuuchiRennrakuMenuItem.setEnabled(menuItemEnable[0][SYUUCHI_RENNRAKU_ITEM]);
        // 図面管理(IV-V1-2-1 ＣＡＤ情報表示→図面管理)
        pCadMenuItem.setEnabled(menuItemEnable[0][PCAD_ITEM]);
        // 災対機器情報
        sdMachineinfoMenuItem.setEnabled(menuItemEnable[0][SD_MACHINE_INFO_ITEM]);
        // 警報マスク一覧
        warnningMaskListMenuItem.setEnabled(menuItemEnable[0][WARNNING_MASKLIST_ITEM]);

        // 通信異常詳細
        newsErrorsyousaiMenuItem.setEnabled((cnt == 1 && menuItemEnable[rowIdx + 1][NEWSERROR_SYOUSAI_ITEM])
                                                || (cnt == 0 && menuItemEnable[0][NEWSERROR_SYOUSAI_ITEM]));
        // 受電形態情報
        teidenninfoMenuItem.setEnabled((cnt == 1 && menuItemEnable[rowIdx + 1][TEIDENN_INFO_ITEM])
                                                || (cnt == 0 && menuItemEnable[0][TEIDENN_INFO_ITEM]));
        // ＥＮＧ情報
        eNGinfoMenuItem.setEnabled((cnt == 1 && menuItemEnable[rowIdx + 1][ENG_INFO_ITEM])
                                                || (cnt == 0 && menuItemEnable[0][ENG_INFO_ITEM]));
        // Ｂ系装置情報
        bMachineinfoMenuItem.setEnabled((cnt == 1 && menuItemEnable[rowIdx + 1][B_MACHINE_INFO_ITEM])
                                                || (cnt == 0 && menuItemEnable[0][B_MACHINE_INFO_ITEM]));
        // マクロ警報情報
        macroWarnninginfoMenuItem.setEnabled((cnt == 1 && menuItemEnable[rowIdx + 1][MACRO_WARNNING_INFO_ITEM])
                                                || (cnt == 0 && menuItemEnable[0][MACRO_WARNNING_INFO_ITEM]));
        // 計測情報
        keisokuinfoMenuItem.setEnabled((cnt == 1) && menuItemEnable[rowIdx + 1][KEISOKU_INFO_ITEM]);
        // 診断情報
        infoMenuItem.setEnabled((cnt == 1) && menuItemEnable[rowIdx + 1][MEASURED_INFO_ITEM]);

        // お客様連絡先一覧（設備）
        custContactlistOfEquipMenuItem.setEnabled(menuItemEnable[0][CUSTCONTACTLIST_OFEQUIP_ITEM]);
        // お客様連絡先一覧（ビル）
        custContactListOfBillMenuItem.setEnabled(menuItemEnable[0][CUSTCONTACTLIST_OFBILL_ITEM]);
        // NTTFFE連絡先一覧
        nttFFEContactListMenuItem.setEnabled(menuItemEnable[0][NTTFFE_CONTACTLIST_ITEM]);
        // 電力会社連絡先一覧
        epcContactListMenuItem.setEnabled(menuItemEnable[0][EPC_CONTACTLIST_ITEM]);
        // メーカ連絡先一覧
        makerContactListMenuItem.setEnabled(menuItemEnable[0][MAKER_CONTACTLIST_ITEM]);
        // 連絡・配信
        rennrakuPostMenuItem.setEnabled(menuItemEnable[0][RENNRAKU_POST_ITEM]);
    }

    /**
     * <p>[概 要] 対応基本ＩＤに関連する情報リストを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param infoMap 情報マップ
     * @param basicBO 対応基本情報
     * @return 情報リスト
     */
    private static List getTaiouInfoList(Map infoMap, SupportBasicOutputBO basicBO) {
        if (infoMap == null || basicBO == null) {
            return null;
        }
        long taiouId = basicBO.getTaiouId();
        List infoList = (List) infoMap.get(new Long(taiouId));
        return infoList;
    }

    /**
     * <p>[概 要] 監視装置ＩＤに関連する情報リストを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param infoMap 監視装置運転情報リスト
     * @param sotiId 装置ＩＤ
     * @return 情報リスト
     */
    private static List getRunStatusInfoList(Map infoMap, String sotiId) {
        // 対応履歴の運転情報マップ
        List runinfoList = null;
        if (sotiId != null && sotiId.trim().length() > 0
                && infoMap != null) {
            runinfoList = (List) infoMap.get(sotiId);
        }
        return runinfoList;
    }

    /**
     * <p>[概 要] 対応履歴ＩＤに関連する情報リストを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param infoMap 計測情報リスト
     * @param taiouRid 対応履歴ＩＤ
     * @return 情報リスト
     */
    private static List getKeisokuInfoList(Map infoMap, long taiouRid) {
        // 対応履歴の運転情報マップ
        List keisokuList = null;
        if (taiouRid != NullValueConstants.LONG_NULL && infoMap != null) {
            keisokuList = (List) infoMap.get(new Long(taiouRid));
        }
        return keisokuList;
    }

    // CWK2-0067SP 追加開始
    /**
     * <p>[概 要] 上限値チェックを行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return チェック結果
     */
    private boolean checkUpperLimitValue() {

        int selection = 0;
        boolean[] idx = getSelectedIndex();
        for (int i = 0; i < idx.length; i++) {
            if (idx[i]) {
                selection++;
            }
        }
        if (MHH.isDebug()) {
            MHH.debug("選択数 = " + selection);
        }

        // 上限値のデフォルト値
        int limit = DEFAULT_SELECT_UPPER_LIMIT;
        // 選択数の上限値を取得
        String str = AdhocConfigMap.get(AdhocConfigMapKeys.SELECT_UPPER_LIMIT_VALUE);
        if (str != null) {
            limit = Integer.parseInt(str);
        }

        if (MHH.isDebug()) {
            MHH.debug("選択数の上限値 = " + limit);
        }

        // 選択数が上限値を超えた場合
        if (selection > limit) {
            return false;
        }
        return true;
    }

    /**
     * <p>[概 要] 上限値エラーダイアログの表示を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void showLimitErrorDialog() {

        SimpleDateFormat sdf = new SimpleDateFormat("MM'/'dd' 'HH':'mm");

        // 選択数の上限値を取得
        String limit = AdhocConfigMap.get(AdhocConfigMapKeys.SELECT_UPPER_LIMIT_VALUE);
        if (limit == null) {
            limit = String.valueOf(DEFAULT_SELECT_UPPER_LIMIT);
        }

        BaseDialog errorDialog = BaseDialog.createDialog(this,
                this.getTitle(),
                sdf.format(new Date()),
                DialogConstants.BUTTON_KIND_OK,
                DialogConstants.MESSAGE_KIND_ERROR,
                SELECT_UPPER_LIMIT_ERROR,
                new String[]{limit});

        errorDialog.showDialog();
    }
    // CWK2-0067SP 追加終了

    /**
     * <p>[概 要] 画面の再表示フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFlg 画面表示フラグ
     * @return 画面表示フラグ
     */
    private synchronized boolean setDisplayOn(boolean newFlg) {
        if (!newFlg) {
            displayOnFlg = false;
            return false;
        } else {
            if (displayOnFlg) {
                return true;
            } else {
                displayOnFlg = true;
                return false;
            }
        }
    }

    /**
     * <p>[概 要] 監視画面からの遷移かを判断します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newGamenID 画面ID
     * @return 監視画面からの遷移の場合：true
     */
    private boolean isFromKansi(String newGamenID) {
        if (newGamenID == null) {
            return false;
        }

        if (newGamenID.equals("A010200")
                || newGamenID.equals("A020100")
                //v2_2-18変更行
                //|| newGamenID.equals("A020300")
                || newGamenID.equals("A280100")    // A280100 停電監視
                || newGamenID.equals("A020500")
                || newGamenID.equals("A020700")
                || newGamenID.equals("A021000")
                || newGamenID.equals("A021200")) {
            return true;
        }
        return false;
    }

    /**
     * <p>[概 要] 対応情報詳細機能で使用するチェックボックスのディスパッチャーです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
     * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
     * <p>$Revision: 1.4 $</p>
     * @author 西村 正英
     */
    private final class ActionDispatcher extends JButton {

        /**
         * 履歴情報格納変数です。
         */
        private static final String rcsid = "$Id: SupportInfoCL.java,v 1.4 2017/06/02 05:39:16 soya.suzuki Exp $";

        /**
         * ディスパッチ対象です。
         */
        private AbstractButton dispatchTarget = null;

        /**
         * <p>[概 要] コンストラクタです。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * @param newDispatchTarget ディスパッチ対象
         */
        ActionDispatcher(AbstractButton newDispatchTarget) {

            this.dispatchTarget = newDispatchTarget;
            setOpaque(false);
            setFocusable(false);
            addActionListener(new ActionListener() {

                public void actionPerformed(ActionEvent e) {

                    eventDispatch();
                }
            });
        }

        /**
         * <p>[概 要] ディスパッチ対象のイベントを実行します。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         */
        private void eventDispatch() {

            dispatchTarget.doClick();
        }
    }

    // CWK2-0057 FC 追加開始
    /**
     * <p>[概 要] カラムヘッダーの記事表示ボタン又は非表示ボタンを押下すると呼び出されます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param e アクションイベント
     * @param hiddenFlag 非表示の場合は true、そうでなければ false
     */
    private void buttonAllHiddenChangedActionPerformed(ActionEvent e, boolean hiddenFlag) {

        // スナップショットを取得
      
        //List snapshot = table1.getSnapShotGroupRowList();
        List snapshot = scrollTable.getSnapShotGroupRowList();

        int maxSize = snapshot.size();
        for (int i = 0; i < maxSize; i++) {

            // 行グループを取得
            IBaseTableRowGroup tableRowGroup = (IBaseTableRowGroup) snapshot.get(i);
            // 行グループの行数を取得
            int rowCount = tableRowGroup.getGroupRowCount();
            // 行グループの行数を判定(3行以上の場合は、詳細行有り)
            if (4 < rowCount) {

                // 行グループより1番目の行を取得
                IBaseTableRow tablerow = tableRowGroup.getTableRow(0);
                // 1番目の行に詳細行表示ボタン又は詳細行非表示ボタンがある場合
                if (!tablerow.getValueAt(17).equals("")) {

                    // 1番目の行より詳細行表示ボタン又は詳細行非表示ボタンを取得
                    BaseButton button = (BaseButton) tablerow.getValueAt(17);

                    // 詳細行表示の場合
                    if (!hiddenFlag) {

                        button.setText("▲");
                    } else {

                        button.setText("▼");
                    }
                }

                // データヴューを取得
                // IV-V1-2-1 削除開始
//                BaseTableDataView dataView = (BaseTableDataView) table1.getDataView();
//                int viewRowIndex = dataView.getViewRowIndex(tableRowGroup);
//                if (0 <= viewRowIndex) {
//
//                    for (int j = 4; j < rowCount; j++) {
//
//                        int index = viewRowIndex + j;
//                        // 行グループより行を取得
//                        tablerow = tableRowGroup.getTableRow(j);
//                        // 行の表示フラグを設定
//                        tablerow.setHidden(hiddenFlag);
//                        // 行グループの表示フラグを設定
//                        table1.setRowHidden(index, tablerow.isHidden());
//                    }
//                }
                // IV-V1-2-1 削除終了
            }
        }
    }
    // CWK2-0057 FC 追加終了

    //CWK2-0027MA 追加開始
    /**
     * <p>[概 要] コードがnullの場合に？や－の文字列をnullに変換します。</p>
     * <p>[詳 細] 対応履歴登録時の為の逆コンバータ。</p>
     * <p>[備 考] 逆ハイフンハテナ対応の手入力用。</p>
     * @param val 変換対象の文字列
     * @return 変換後の文字列
     */
    private String cnvStringNmtoNullHand(String val) {

        if (val != null) {
            // ブランク削除
            val = val.trim();
            // 文字列にー？がある場合はnullにして返す
            if (val.length() == 1
                && (val.equals(STR_NULL) || val.equals(STR_NO_DATA))) {
                val = null;
            }
        }
        // CWK2-0040SI4 修正終了

        return val;
    }
    //CWK2-0027MA 追加終了

    /**
     * <p>[概 要] 外部システムを URL 起動処理から返却されたコードの通知を受けます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴]  2009/08/19  追加<br>
     *            2017/12/06 III-V1-5-11 変更</p>
     * @param code 外部システムを URL 起動処理から返却されたコード
     */
    public void callBackExternalSystemUrlCode(int code) {

        if (code != SSOConst.SSO_MSG_GENERAL_SUCCESS) {
            // III-V1-5-11 追加開始
            if (code == SsoBrowserGetOpcSbtCdReplyMsgBO.SERVER_ERROR_CD) {
                BaseDialog dialog = BaseDialog.createDialog(this, this.getTitle(), null,
                        DialogConstants.BUTTON_KIND_OK,
                        DialogConstants.MESSAGE_KIND_ERROR, MESSAGE_ID_CONNECT_EXCEPTION,
                        MESSAGE_PARAM);

                dialog.showDialog();
            } else if (code == SsoBrowserGetOpcSbtCdReplyMsgBO.OPC_ERROR_CD) {
                BaseDialog dialog = BaseDialog.createDialog(this, this.getTitle(), null,
                        DialogConstants.BUTTON_KIND_OK,
                        DialogConstants.MESSAGE_KIND_ERROR, GET_OPC_ERROR);

                dialog.showDialog();
            } else if (code == SsoBrowserGetOpcSbtCdReplyMsgBO.SYS_ERROR_CD) {
                BaseDialog dialog = BaseDialog.createDialog(this, this.getTitle(), null,
                        DialogConstants.BUTTON_KIND_OK,
                        DialogConstants.MESSAGE_KIND_ERROR, MESSAGE_ID_EXCEPTION);

                dialog.showDialog();
            } else {
                // III-V1-5-11 追加終了
                BaseDialog urldialog = BaseDialog.createDialog(this,
                        this.getTitle(), null,
                        DialogConstants.BUTTON_KIND_OK,
                        DialogConstants.MESSAGE_KIND_ERROR,
                        MESSAGE_ID_URL_ERROR,
                        new String[] {String.valueOf(code)});
    
                urldialog.showDialog();
    
                // ログ出力
                WarningLogHelper logHelper = new WarningLogHelper();
                logHelper.setExecutorName(this.getTitle());
                logHelper.setUserId((ClientCommonInfo.getInstance()).getUserId());
                logHelper.setMessageId(MESSAGE_ID_URL_WARN_LOG);
                logHelper.setMessageValues(new String[] {String.valueOf(code)});
                logHelper.writeLog();
            // III-V1-5-11 追加行
            }
        // II-V1-5-7 変更開始
        //}
        } else {
            if (MHH.isDebug()) {
                MHH.debug("他システム連携機能（Ｗｅｂ起動処理）からの返却値は正常です。"
                        + "返却値：" + code);
            }
        }
        // II-V1-5-7 変更終了
    }

    /**
     * <p>[概 要] 外部システムを URL 起動処理の例外の通知を受けます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] このときにログの出力は行っていません。</p>
     * <p>[履 歴]  2009/08/19 v4-3-2 追加</p>
     * @param e 外部システムを URL 起動処理の例外
     */
    public void callBackExternalSystemUrlException(Exception e) {

        BaseDialog urldialog = BaseDialog.createDialog(this,
                this.getTitle(), null,
                DialogConstants.BUTTON_KIND_OK,
                DialogConstants.MESSAGE_KIND_ERROR,
                MESSAGE_ID_EXCEPTION);
        urldialog.showDialog();
        // ログ出力
        FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
        logHelper.setExecutorName(this.getTitle());
        logHelper.setUserId((ClientCommonInfo.getInstance()).getUserId());
        logHelper.setMessageId(SYSTEM_ERROR_MESSAGE);
        // Exception を付与
        logHelper.setException(e);
        logHelper.writeLog();
    }
    /**
     * <p>[概 要] 設備状態テーブルのマウスリスナークラスです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
     *            使用するためには外部での同期が必要になります。</p>
     * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
     * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
     * <p>$Revision$</p>
     * @author 金
     */
    //TODO JTable対応
    protected final class SupportInfoTableMouseListener extends MouseAdapter {
        /**
         * <p>[概 要] コンポーネント上でマウスがクリックされると呼び出されます。</p>
         * <p>[詳 細] 特にありません。</p>
         * <p>[備 考] 特にありません。</p>
         * 
         * @param event
         * @see java.awt.event.MouseListener#mouseClicked(java.awt.event.MouseEvent)
         */
        public void mouseClicked(MouseEvent event) {

            Point cp = event.getPoint();

            int cpRow = fixedTable.rowAtPoint(cp);
            int cpColumn = fixedTable.columnAtPoint(cp);

            try {
                if (cpRow >= 0 && cpRow < fixedTable.getRowCount() && cpColumn >= 0
                        && cpColumn < fixedTable.getColumnCount()) {
                    if (cpColumn == 0) {
                        Object value = fixedTable.getValueAt(cpRow, cpColumn);
                        if (value instanceof JCheckBox) {
                            JCheckBox checkBox = (JCheckBox) value;
                            checkBox.setSelected(!checkBox.isSelected());
                            
                            if (checkBox.isSelected()) {
                              //選択の場合
                              checkCount++;
                              setMenuItemsEnableStatus();
                            } else {
                              //非選択の場合
                              checkCount--;
                              setMenuItemsEnableStatus();
                            }
                            
                            //チェックボックスが活性化された場合だけチェック処理を行う
//                            if(checkBox.isEnabled()) {
//                                int selectedCount = checkSelectedCount();
//                                if(checkBox.isSelected() || selectedCount <= 1) {
//                                  
//                                  if((selectedCount + 1) == 2) {
//                                    executeBtnFlg = true;
//                                    setEnabledFrameComponents(true);
//                                  } else {
//                                    executeBtnFlg = false;
//                                    setEnabledFrameComponents(true);
//                                  }
//                                }else {
//                                    createMsg();
//                                }
//                            }
                            
                            BaseTableDataModel tableDataModel =
                                    (BaseTableDataModel) fixedTable.getModel();
                            // IV-V1-2-1 削除行
                            //Object value2 = tableDataModel.getValueAt(cpRow, cpColumn);
                            if (cpRow < tableDataModel.getRowCount()) {
                                ((BaseTableDataModel) fixedTable.getModel())
                                        .fireTableCellUpdated(cpRow, cpColumn);
                                fixedTable.setValueAt(checkBox, cpRow, cpColumn);
                            }
                        }
                    }
                }
            } catch (ArrayIndexOutOfBoundsException e) {
             // 対応する必要はありません
            }
        }
    }
}

/*
 * $Log: SupportInfoCL.java,v $
 * Revision 1.4  2017/06/02 05:39:16  soya.suzuki
 * III-V1-5-10 変更 CDレビュー反映（1.コメントにスペースを挿入）
 *
 */
