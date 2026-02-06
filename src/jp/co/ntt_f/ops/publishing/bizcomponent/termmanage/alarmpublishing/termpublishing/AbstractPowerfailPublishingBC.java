package jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.alarmpublishing.termpublishing;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.log.ErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.LogUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.bizcomponent.updatepublishinginfo.TerminalBO;
import jp.co.ntt_f.ops.common.constants.GykknsFlgConstants;
import jp.co.ntt_f.ops.common.constants.HeHuFlgConstants;
import jp.co.ntt_f.ops.common.constants.KansiFlagConstants;
import jp.co.ntt_f.ops.common.constants.KeihoKakuninFlgConstants;
import jp.co.ntt_f.ops.common.constants.MikakuFlgConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.UserDivCdConstants;
import jp.co.ntt_f.ops.message.cs.common.PowerfailBO;
import jp.co.ntt_f.ops.message.cs.common.PowerfailDetailBO;
import jp.co.ntt_f.ops.publishing.bizcomponent.base.AbstractPublishingCommunicationBC;
import jp.co.ntt_f.ops.publishing.common.services.bizobject.PublisherParameterBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 停電電文配信機能抽象クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>[履 歴] 2007/1/24 v2_2-18 新規
 *            2007/3/5  CW22-0105 SIバグ修正
 *            2007/3/8  CW22-0147 SIバグ修正</p>
 * <p>Copyright(c) 2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2007/1/24 山田 直樹 初版
 * @author 2007/3/5  山田 直樹 CW22-0105 SIバグ修正
 * @author 2007/3/8  山田 直樹 CW22-0147 SIバグ修正
 * @see AbstractPublishingCommunicationBC
 */
public abstract class AbstractPowerfailPublishingBC extends AbstractPublishingCommunicationBC {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AbstractPowerfailPublishingBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(AbstractPowerfailPublishingBC.class);

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "停電電文配信機能抽象クラス";

    /**
     * コネクションです。
     */
    protected DBConnection conn = null;

    /**
     * 配信警報リストです。
     */
    private List publishDetailList = new ArrayList();


    /**
     * データが無い場合に出力する異常ログのメッセージ ID です。
     */
    protected static final String NOT_FOUND_DATA = "LZ00108";

    /**
     * サービスセンタエンティティのエンティティ名称です。
     */
    private static final String E_SC = "E_SC";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] コンテキストを指定してインスタンスを初期化します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     */
    protected AbstractPowerfailPublishingBC(BusinessComponentContext context) {
        super(context);
    }

    /**
     * <p>[概 要] 停電電文配信機能抽象クラスを実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
        throws BusinessComponentException, EscapeBusinessComponentException {

        if (MHH.isDebug()) {
            MHH.debug(FUNCTION_NAME + " 開始<<<<<<<<");
        }

        // コネクションを取得
        conn = (DBConnection)context.get(DB_CONNECTION_KEY);

        // 電文を解析
        TerminalBO termInfo = (TerminalBO)context.get(TerminalBO.TERM_INFO);
        PowerfailBO alarm = (PowerfailBO)context.get(ICsMessage.RESPONSE_MESSAGE_KEY);

        // 電文単位の情報を検索パラメータに設定
        PublisherParameterBO param = setParamAlarmInfo(termInfo, alarm);

        // 警報電文の配信有無チェック
        if (!checkAlarm(param)) {
            return;
        }
        if (MHH.isDebug()) {
            MHH.debug("[配信][電文配信有無チェック]  " + param.getTermId());
        }

        // 警報リストを取得
        List detailList = alarm.getDetailList();

        // 警報単位の警報配信処理
        int detailCount = detailList.size();
        for (int i = 0; i < detailCount; i++) {
            if (MHH.isDebug()) {
                MHH.debug("処理対象停電警報情報（" + i + ")[" + termInfo.getTermId() + "] = "
                        + ((PowerfailDetailBO)detailList.get(i)).toString());
            }
            editDetail(param, (PowerfailDetailBO)detailList.get(i), termInfo);
        }

        if (MHH.isDebug()) {
            MHH.debug("配信停電警報数[" + termInfo.getTermId() + "] = " + publishDetailList.size());
        }

        //停電の電文IDを設定
        alarm.setMessageId(PowerfailBO.MESSAGE_ID);

        // 警報電文を配信
        if (publishDetailList.size() > 0) {
            alarm.setDetailList(publishDetailList);
            if (MHH.isDebug()) {
                MHH.debug("警報電文[" + termInfo.getTermId() + "] = " + alarm.toString());
            }
            sendSpecificTerminal(termInfo.getTermId(), alarm);
        }

        if (MHH.isDebug()) {
            MHH.debug(FUNCTION_NAME + " 終了>>>>>>>>");
        }
    }

    /**
     * <p>[概 要] 警報電文情報を配信サーバ用検索パラメータに設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param termInfo 端末情報
     * @param alarm 警報電文
     * @return 配信サーバ用検索パラメータ
     */
    private PublisherParameterBO setParamAlarmInfo(TerminalBO termInfo, PowerfailBO alarm) {

        PublisherParameterBO param = new PublisherParameterBO();

        param.setSitenCd(alarm.getSitenCd());
        param.setEigyoCd(alarm.getEigyoCd());
        param.setScCd(alarm.getScCd());
        param.setBillId(alarm.getBillId());

        param.setTermId(termInfo.getTermId());
        param.setTermSbt(termInfo.getTermSbt());
        param.setKtermSbt(termInfo.getKtermSbt());

        if (MHH.isDebug()) {
            MHH.debug("-----ビル停電検索パラメータ START-----");
            MHH.debug("ブロック支店CD【" + param.getSitenCd() + "】");
            MHH.debug("県域支店CD【" + param.getEigyoCd() + "】");
            MHH.debug("サービスセンタCD【" + param.getScCd() + "】");
            MHH.debug("ビルID【" + param.getBillId() + "】");
            MHH.debug("監視資産管理会社CD【" + param.getBillId() + "】");
            MHH.debug("端末管理ID【" + param.getTermId() + "】");
            MHH.debug("端末種別CD【" + param.getTermSbt() + "】");
            MHH.debug("監視端末種別CD【" + param.getKtermSbt() + "】");
            MHH.debug("-----ビル停電検索パラメータ END-----");
        }

        return param;
    }

    /**
     * <p>[概 要] 警報電文の配信有無を判断します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param param 配信サーバ用検索パラメータ格納クラス
     * @return 配信有無
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     */
    protected abstract boolean checkAlarm(PublisherParameterBO param)
            throws BusinessComponentException;

    /**
     * <p>[概 要] 警報単位の警報配信処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param param 配信サーバ用検索パラメータ
     * @param detail 警報情報
     * @param term   端末情報
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     */
    private void editDetail(PublisherParameterBO param, PowerfailDetailBO detail, TerminalBO term)
            throws BusinessComponentException {

        int keihoKakuninFlg = 0;

        // 警報単位の警報情報を検索パラメータに設定
        param = setParamDetailInfo(param, detail);

        // 警報の配信有無チェック
        if (!checkDetail(param, detail)) {
            return;
        }

        if (MHH.isDebug()) {
            MHH.debug("[配信][詳細配信有無チェック]  " + param.getTermId());
        }

        // 警報確認フラグを設定
        try {

            // 警報確認フラグを取得
            keihoKakuninFlg = getKeihoKakuninFlg(param);

            if (MHH.isDebug()) {
                MHH.debug("警報確認フラグ【" + keihoKakuninFlg + "】");
            }

            // CW22-0105 SI 変更開始
            // 警報確認フラグが確認有りでなくかつ、個別監視の統制端末でない場合、確認済みを設定
			//if (keihoKakuninFlg != KeihoKakuninFlgConstants.FLAG_ON
			//        && term.getTermSbt() != UserDivCdConstants.REGULATION_TERMINAL_USER
			//        && term.getKansiFlg() != KansiFlagConstants.INDIVIDUAL) {
			//    detail.setFirstGenFlg(MikakuFlgConstants.CONFIRMED);
			//    detail.setLatestGenFlg(MikakuFlgConstants.CONFIRMED);
			//
			//    if (detail.getFirstRestId() != NullValueConstants.LONG_NULL) {
			//        detail.setFirstRestFlg(MikakuFlgConstants.CONFIRMED);
			//    }
			//    if (detail.getLatestRestId() != NullValueConstants.LONG_NULL) {
			//        detail.setLatestRestFlg(MikakuFlgConstants.CONFIRMED);
			//    }
			//}
            
            // 警報確認無しの場合、確認フラグに確認済みを設定
            if (keihoKakuninFlg == KeihoKakuninFlgConstants.FLAG_OFF) {
            	if (MHH.isDebug()) {
                    MHH.debug("確認フラグ設定：確認済み");
                }
            	// 初回発生確認フラグ設定
            	detail.setFirstGenFlg(MikakuFlgConstants.CONFIRMED);

                // 初回復旧確認フラグ設定
    			if (detail.getFirstRestId() != NullValueConstants.LONG_NULL) {
    				detail.setFirstRestFlg(MikakuFlgConstants.CONFIRMED);
    				}
            	// 最新発生確認フラグ設定
    			detail.setLatestGenFlg(MikakuFlgConstants.CONFIRMED);

    			// 最新復旧フラグ設定
    			if (detail.getLatestRestId() != NullValueConstants.LONG_NULL) {
    				detail.setLatestRestFlg(MikakuFlgConstants.CONFIRMED);
    			}
    		// 警報確認有り
            } else {
            	// 個別監視の監視端末、統制端末の場合、特に処理なし
            	if ((term.getKansiFlg() == KansiFlagConstants.INDIVIDUAL && term.getTermSbt() == UserDivCdConstants.MONITORING_TERMINAL_USER)
            			|| (term.getKansiFlg() == KansiFlagConstants.INDIVIDUAL && term.getTermSbt() == UserDivCdConstants.REGULATION_TERMINAL_USER)) {
            		if (MHH.isDebug()) {
                        MHH.debug("確認フラグ設定：電文まま");
                    }
                // 個別監視の監視端末、統制端末以外の場合、確認フラグに未確認を設定
            	} else {
            		// CW22-0147 SI 変更開始
					//if (MHH.isDebug()) {
					//    MHH.debug("確認フラグ設定：未確認");
					//}
					//detail.setFirstGenFlg(MikakuFlgConstants.NOT_CONFIRMED);
					//detail.setLatestGenFlg(MikakuFlgConstants.NOT_CONFIRMED);
					//if (detail.getFirstRestId() != NullValueConstants.LONG_NULL) {
					//	detail.setFirstRestFlg(MikakuFlgConstants.NOT_CONFIRMED);
					//	}
					//if (detail.getLatestRestId() != NullValueConstants.LONG_NULL) {
					//	detail.setLatestRestFlg(MikakuFlgConstants.NOT_CONFIRMED);
					//}
        			
        			if (MHH.isDebug()) {
                        MHH.debug("確認フラグ設定：個別監視の監視端末、統制端末以外");
                    }
        			
        			// 初回発生確認フラグ設定
        			// 初回発生の場合
        			if (detail.getTeidenNum() == 1 
    			    		&& detail.getHanteiHeHuFlg() == HeHuFlgConstants.GENERATING) {
        				// 未確認を設定
        				detail.setFirstGenFlg(MikakuFlgConstants.NOT_CONFIRMED);
        			// 初回発生以外の場合
        			} else {
                        // 確認済みを設定
        				detail.setFirstGenFlg(MikakuFlgConstants.CONFIRMED);
        			}
            		
        			// 初回復旧確認フラグ設定
        			if (detail.getFirstRestId() != NullValueConstants.LONG_NULL) {
                        // 初回復旧の場合
    		    		if (detail.getTeidenNum() == 1 
    		    				&& detail.getHanteiHeHuFlg() == HeHuFlgConstants.RESTORATION){
    		    		    // 未確認を設定
    		    			detail.setFirstRestFlg(MikakuFlgConstants.NOT_CONFIRMED);
                        // 初回復旧以外の場合
        				} else {
                            // 確認済みを設定
    		    			detail.setFirstRestFlg(MikakuFlgConstants.CONFIRMED);
        				}
        			}
        			
        			// 最新発生確認フラグ設定
        			// 発生の場合
        			if (detail.getHanteiHeHuFlg() == HeHuFlgConstants.GENERATING) {
        				// 未確認を設定
        				detail.setLatestGenFlg(MikakuFlgConstants.NOT_CONFIRMED);
        			// 発生以外(復旧)の場合
        			} else {
                        // 確認済みを設定
        				detail.setLatestGenFlg(MikakuFlgConstants.CONFIRMED);
        			}
        			
        			// 最新復旧確認フラグ設定
        			if (detail.getLatestRestId() != NullValueConstants.LONG_NULL) {
        				// 未確認を設定
        				detail.setLatestRestFlg(MikakuFlgConstants.NOT_CONFIRMED);
        			}
        			
                    // CW22-0147 SI 変更終了
            	}
            }
            // CW22-0105 SI 変更終了

        } catch (BusinessComponentException bcEx) {
            writeFatalErrorLog(bcEx);

            // 各確認フラグに警報確認無しを設定
            detail.setFirstGenFlg(MikakuFlgConstants.CONFIRMED);
            detail.setLatestGenFlg(MikakuFlgConstants.CONFIRMED);

            if (detail.getFirstRestId() != NullValueConstants.LONG_NULL) {
                detail.setFirstRestFlg(MikakuFlgConstants.CONFIRMED);
            }
            if (detail.getLatestRestId() != NullValueConstants.LONG_NULL) {
                detail.setLatestRestFlg(MikakuFlgConstants.CONFIRMED);
            }
        }
        if (MHH.isDebug()) {
            MHH.debug("停電警報詳細【" + detail + "】");
        }

        publishDetailList.add(detail);
    }

    /**
     * <p>[概 要] 警報情報を配信サーバ用検索パラメータに設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param param 配信サーバ用検索パラメータ
     * @param detail 警報情報
     * @return 配信サーバ用検索パラメータ
     */
    protected abstract PublisherParameterBO setParamDetailInfo(
            PublisherParameterBO param, PowerfailDetailBO detail);

    /**
     * <p>[概 要] 警報電文の配信有無を判断します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param param 配信サーバ用検索パラメータ格納クラス
     * @param detail 警報情報
     * @return 配信有無
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     */
    protected abstract boolean checkDetail(PublisherParameterBO param, PowerfailDetailBO detail)
            throws BusinessComponentException;

    /**
     * <p>[概 要] 警報確認フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param param 配信サーバ用検索パラメータ格納クラス
     * @return 警報情報
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     */
    protected abstract int getKeihoKakuninFlg(PublisherParameterBO param)
            throws BusinessComponentException;


    /**
     * <p>[概 要] 監視警報種別の監視設定を検索します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param param 配信サーバ用検索パラメータ
     * @return 監視設定有無
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     */
    protected boolean checkKeihoSbt(PublisherParameterBO param)
            throws BusinessComponentException {

        // 監視警報種別の監視設定をチェック
        int count = 0;
        SelectKansiKeihoSbtDAO selKansiKeihoSbt = new SelectKansiKeihoSbtDAO();

        try {
            count = ((Integer)(((ArrayList)selKansiKeihoSbt.select(conn, param)).get(0))).intValue();

        } catch (SQLException sqlEx) {
            throw new BusinessComponentException(sqlEx.getMessage(), sqlEx);
        }

        if (count > 0) {
            return true;
        }

        return false;
    }


    /**
     * <p>[概 要] サービスセンタが業拡サービスセンタであるかどうかを判断します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param param 配信サーバ用検索パラメータ
     * @return 業拡サービスセンタである場合はtrue、そうでない場合はfalse
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     */
    protected boolean checkSc(PublisherParameterBO param)
            throws BusinessComponentException {

        // 業拡用監視フラグを取得
        ArrayList resultAl;
        SelectGykknsFlgDAO selGykknsFlg = new SelectGykknsFlgDAO(FUNCTION_NAME, null);

        try {
            resultAl = (ArrayList)selGykknsFlg.select(conn, param);

        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }

        if (resultAl.size() > 0) {
            int gykknsFlg = ((Integer)resultAl.get(0)).intValue();

            // 業拡サービスセンタである場合
            if (gykknsFlg == GykknsFlgConstants.FLAG_ON) {
                return true;
            }

        } else {
            writeErrorLog("LZ00108", new String[]{E_SC, "scCd=" + param.getScCd()}, null);
            throw new BusinessComponentException(null);
        }

        return false;
    }

    /**
     * <p>[概 要] 異常ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param messageId エラーメッセージID
     * @param e 例外
     * @param strList 置換文字列
     */
    protected void writeErrorLog(String messageId, String[] strList, Throwable e) {

        ErrorLogHelper logHelper = new ErrorLogHelper();
        logHelper.setException(e);
        logHelper.setExecutorName(getFunctionName());
        logHelper.setMessageId(messageId);
        logHelper.setMessageValues(strList);
        logHelper.writeLog();
    }

    /**
     * <p>[概 要] 予期できないシステム異常ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param e 例外
     */
    protected void writeFatalErrorLog(Exception e) {

        FatalErrorLogHelper logHelper = LogUtil.createFatalErrorLogHelper(
                getFunctionName(),
                null,
                new BusinessComponentException(e.getMessage(), e)
                );

        logHelper.writeLog();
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
 * $Log: AbstractPowerfailPublishingBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 * Revision 1.4  2007/03/08 12:06:13  n-yamada
 * SI修正(CW22-0147 SI)
 *
 * Revision 1.3  2007/03/06 09:23:53  n-yamada
 * SI修正(CW22-0105 SI)
 *
 * Revision 1.2  2007/02/27 12:00:37  n-yamada
 * JTEST Complete
 *
 * Revision 1.1  2007/02/23 02:27:42  n-yamada
 * UT Complete
 *
 */