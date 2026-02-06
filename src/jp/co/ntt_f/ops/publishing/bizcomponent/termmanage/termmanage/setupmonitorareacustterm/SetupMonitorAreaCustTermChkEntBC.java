package jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.termmanage.setupmonitorareacustterm;

import java.math.BigDecimal;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.HintClause;
import jp.co.ntt_f.ops.base.util.db.OrderByClause;
import jp.co.ntt_f.ops.base.util.db.SelectClause;
import jp.co.ntt_f.ops.base.util.db.SimpleSQLExecuter;
import jp.co.ntt_f.ops.base.util.db.WhereClause;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.SetteiCdAllValConstants;
import jp.co.ntt_f.ops.message.cs.termmanage.termmanage.setupmonitorareacustterm.SetupMonitorAreaCustTermBO;
import jp.co.ntt_f.ops.publishing.bizcomponent.base.AbstractPublishingBC;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 他社資産設定登録チェックビジネスコンポーネントです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>[履 歴] 2006/04/20 CWK2-0032FC 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2006/04/20 上間 祐芳 CWK2-0032FC 警報種別・端子種別のみ変更、または設定変更なしでの登録ボタン押下時には他社資産設定をクリアしないように修正。
 * @author 木下 章子
 */
public final class SetupMonitorAreaCustTermChkEntBC extends AbstractPublishingBC {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SetupMonitorAreaCustTermChkEntBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "SETUP_MONITOR_AREA_CUST_TERM_CHK_ENT_BC";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(SetupMonitorAreaCustTermChkEntBC.class);

    /**
     * ヒント句 (SELECT) です。
     */
    private String hintComment = DBUtil.createSelHintComment("SetupMonitorAreaCustTermChkEntBC");

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public SetupMonitorAreaCustTermChkEntBC(BusinessComponentContext context) {
        super(context);
    }

    /**
     * <p>[概 要] コンポーネントのメイン処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
        throws BusinessComponentException, EscapeBusinessComponentException {

            // コネクションの取得
            DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);
            AbstractCsMessage req = (AbstractCsMessage)context.get(ICsMessage.REQUEST_MESSAGE_KEY);
            // 電文返信用BOの作成
            SetupMonitorAreaCustTermBO resMessage = (SetupMonitorAreaCustTermBO)req;

            try {
                if (MHH.isDebug()) {
                    MHH.debug(FUNCTION_NAME + resMessage.toString());
                }

                // SQLEXECオブジェクトの生成
                SelectClause select = new SelectClause();
                WhereClause where = new WhereClause();
                OrderByClause order = new OrderByClause();
                HintClause hint = new HintClause();

                // ヒント句を設定
                hint.setComment(hintComment);

                Iterator it = null;
                int count = 0;
                int cursor = 0;
                boolean defFlg = false;
                ArrayList list = null;
                HashMap data = null;
                SetupMonitorAreaCustTermBO inpData = null;

                // お客様用監視区域設定を差異チェックする
                select.clear();
                where.clear();
                order.clear();

                select.column("A_SITEN_CD");
                select.column("A_EIGYO_CD");
                select.column("A_SC_CD");
                select.column("A_BILL_ID");
                // CWK2-0032FC 修正開始
                //where.stringColumn("A_TERM_ID").equal(resMessage.getTermId());
                where.stringColumn("A_TERM_ID").equal(resMessage.getTermManageId());
                // CWK2-0032FC 修正終了
                order.column("A_SITEN_CD").asc();
                order.column("A_EIGYO_CD").asc();
                order.column("A_SC_CD").asc();
                order.column("A_BILL_ID").asc();
                count = SimpleSQLExecuter.selectCount(conn, "E_OK_KAN_AREA", where, hint);
                list = (ArrayList)resMessage.getDetail();

                // 入力データと登録データのレコード数を比較する
                if (count == list.size()) {
                    it = SimpleSQLExecuter.select(conn, "E_OK_KAN_AREA", select, where, order, hint).iterator();
                    while (it.hasNext()) {
                        data = (HashMap)it.next();
                        inpData = (SetupMonitorAreaCustTermBO)list.get(cursor);

                        // ビルＩＤ
                        String billId = ((String)data.get("A_BILL_ID")).trim();
                        if (!billId.equals(inpData.getBillId())) {
                            // 差異があればフラグを真にする
                            if (MHH.isDebug()) {
                                MHH.debug("お客様用監視区域設定で差異（ビルＩＤ）を発見");
                            }
                            defFlg = true;
                            break;
                        }
                        // ビルＩＤが"０"の場合のみ、以下の判定を行う
                        if (!billId.equals(Integer.toString(SetteiCdAllValConstants.ALL_VAL))) {
                            continue;
                        }

                        // サービスセンタＣＤ
                        int scCd = ((BigDecimal)data.get("A_SC_CD")).intValue();
                        if (scCd != inpData.getScCd()) {
                            // 差異があればフラグを真にする
                            if (MHH.isDebug()) {
                                MHH.debug("お客様用監視区域設定で差異（サービスセンタＣＤ）を発見");
                            }
                            defFlg = true;
                            break;

                        }
                        // サービスセンタＣＤが"０"の場合のみ、以下の判定を行う
                        if (scCd != SetteiCdAllValConstants.ALL_VAL) {
                            continue;
                        }

                        // 県域支店ＣＤ
                        int eigyoCd = ((BigDecimal)data.get("A_EIGYO_CD")).intValue();
                        if (eigyoCd != inpData.getEigyoCd()) {
                            // 差異があればフラグを真にする
                            if (MHH.isDebug()) {
                                MHH.debug("お客様用監視区域設定で差異（県域支店）を発見");
                            }
                            defFlg = true;
                            break;

                        }
                        // 県域支店ＣＤが"０"の場合のみ、以下の判定を行う
                        if (eigyoCd != SetteiCdAllValConstants.ALL_VAL) {
                            continue;
                        }

                        // ブロック支店
                        if (((BigDecimal)data.get("A_SITEN_CD")).intValue() != inpData.getSitenCd()) {
                            // 差異があればフラグを真にする
                            if (MHH.isDebug()) {
                                MHH.debug("お客様用監視区域設定で差異（ブロック支店ＣＤ）を発見");
                            }
                            defFlg = true;
                            break;
                        }

                        // コレクションのカーソルを進める
                        cursor++;
                    }
                    // コレクションのカーソルをクリアする
                    cursor = 0;
                } else {
                    // 差異があればフラグを真にする
                    if (MHH.isDebug()) {
                        MHH.debug("お客様用監視区域設定で差異（数）を発見");
                    }
                    defFlg = true;
                }
                // カウンターをクリアする
                count = 0;

                // お客様用監視ビル資産管理会社を差異チェックする
                if (!defFlg) {
                    select.clear();
                    where.clear();
                    order.clear();
                    select.column("A_SISNKAI_CD");
                    // CWK2-0032FC 修正開始
                    //where.stringColumn("A_TERM_ID").equal(resMessage.getTermId());
                    where.stringColumn("A_TERM_ID").equal(resMessage.getTermManageId());
                    // CWK2-0032FC 修正終了
                    order.column("A_SISNKAI_CD").asc();
                    count = SimpleSQLExecuter.selectCount(conn, "E_OK_BILL_SISN", where, hint);
                    list = (ArrayList)resMessage.getBildetail();

                    // 入力データと登録データのレコード数を比較する
                    if (count == list.size()) {
                        it = SimpleSQLExecuter.select(conn, "E_OK_BILL_SISN", select, where, order, hint).iterator();
                        while (it.hasNext()) {
                            data = (HashMap)it.next();
                            inpData = (SetupMonitorAreaCustTermBO)list.get(cursor);
                            if (((BigDecimal)data.get("A_SISNKAI_CD")).intValue() != inpData.getSisnkaiCd()) {
                                // 差異があればフラグを真にする
                                if (MHH.isDebug()) {
                                    MHH.debug("お客様用監視ビル資産管理会社で差異（内容）を発見");
                                }
                                defFlg = true;
                                break;
                            }
                            // コレクションのカーソルを進める
                            cursor++;
                        }
                        // コレクションのカーソルをクリアする
                        cursor = 0;
                    } else {
                        // 差異があればフラグを真にする
                        if (MHH.isDebug()) {
                            MHH.debug("お客様用監視ビル資産管理会社で差異（数）を発見");
                        }
                        defFlg = true;
                    }
                    // カウンターをクリアする
                    count = 0;
                }

                // お客様用監視設備資産管理会社を差異チェックする
                if (!defFlg) {
                    select.clear();
                    where.clear();
                    order.clear();
                    select.column("A_SISNKAI_CD");
                    // CWK2-0032FC 修正開始
                    //where.stringColumn("A_TERM_ID").equal(resMessage.getTermId());
                    where.stringColumn("A_TERM_ID").equal(resMessage.getTermManageId());
                    // CWK2-0032FC 修正終了
                    order.column("A_SISNKAI_CD").asc();
                    count = SimpleSQLExecuter.selectCount(conn, "E_OK_KAN_SET_SISN", where, hint);
                    list = (ArrayList)resMessage.getEquipdetail();

                    // 入力データと登録データのレコード数を比較する
                    if (count == list.size()) {
                        it = SimpleSQLExecuter.select(conn, "E_OK_KAN_SET_SISN", select, where, order, hint).iterator();
                        while (it.hasNext()) {
                            data = (HashMap)it.next();
                            inpData = (SetupMonitorAreaCustTermBO)list.get(cursor);
                            if (((BigDecimal)data.get("A_SISNKAI_CD")).intValue() != inpData.getSisnkaiCd()) {
                                // 差異があればフラグを真にする
                                if (MHH.isDebug()) {
                                    MHH.debug("お客様用監視設備資産管理会社で差異（内容）を発見");
                                }
                                defFlg = true;
                                break;
                            }
                            // コレクションのカーソルを進める
                            cursor++;
                        }
                        // コレクションのカーソルをクリアする
                        cursor = 0;
                    } else {
                        // 差異があればフラグを真にする
                        if (MHH.isDebug()) {
                            MHH.debug("お客様用監視設備資産管理会社で差異（数）を発見");
                        }
                        defFlg = true;
                    }
                    // カウンターをクリアする
                    count = 0;
                }

                // 他社資産設定をチェックする
                where.clear();
                where.stringColumn("A_TERM_ID").equal(resMessage.getTermManageId());
                count = SimpleSQLExecuter.selectCount(conn, "E_TAS_SIS", where, hint);

                if (MHH.isDebug()) {
                    MHH.debug("他社資産件数：" + count);
                }

                // 他社資産管理会社を削除するかどうか判断する
                if (count > 0 && defFlg) {
                    resMessage.setTasSysFlg(true);
                }

                if (MHH.isDebug()) {
                    MHH.debug(FUNCTION_NAME + "応答電文" +  resMessage.toString());
                }

                //返信用電文のセット
                context.put(ICsMessage.RESPONSE_MESSAGE_KEY, resMessage);

        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }
    }

    /**
     * <p>[概 要] 実行機能名を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 実行機能名
     */
    public String getFunctionName() {
        return FUNCTION_NAME;
    }
}

/*
 * $Log: SetupMonitorAreaCustTermChkEntBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
